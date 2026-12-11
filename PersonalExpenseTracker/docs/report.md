# Personal Expense Tracker 최종 보고서

- 과목: 자바프로그래밍 (2026학년도 2학기)
- 주제: 개인 소비 기록 관리 시스템 (Personal Expense Tracker)
- 개발 환경: Java 17, Eclipse, Windows
- 프로젝트 난이도: 중 (상·중·하 기준)
- 제출자: 구오보쉰

> ## ⚠️ AI 학습 보조 도구 사용 명시
>
> 본 보고서와 프로그램의 코드는 **본인이 직접 작성한 것**이며, 생성형 AI가 대신
> 작성한 코드는 없습니다. 다만 개발 기간 중 개념 이해와 오류 원인 분석을 위해
> AI 도구를 **학습 보조 수단**으로 활용하였고, 그 범위는 다음과 같습니다.
>
> | 구분 | 내용 |
> | --- | --- |
> | 코드 작성 및 입력 | 본인 |
> | AI 활용 범위 | 개념 설명, 오류 원인 분석, 코드 구조 조언 |
> | AI가 작성한 코드 | 없음 |
> | 외부 코드 사용 | 없음 |
>
> 활용한 참고 자료는 7장 참고문헌에 기재하였다.

---

## 1. 주제 선정 이유

개인 소비를 기록하고 관리하는 일은 학생에게도 필요한 일이지만, 엑셀이나 종이 가계부는
입력과 집계를 매번 손으로 해야 한다는 불편함이 있다. 이 프로젝트는 이러한 불편함을
해결하기 위해, 소비 기록을 콘솔에서 입력하고 자동으로 집계할 수 있는 프로그램을 만드는
것을 목표로 하였다.

주제를 선정한 이유는 다음과 같다.

1. 수업에서 배운 내용을 대부분 활용할 수 있다.
   - 클래스와 객체, 생성자, 접근 제한자 (9~11주)
   - 단순한 구조를 유지한 클래스 설계 (12주)
   - 예외 처리 (13주)
   - List와 ArrayList (13주)
   - 파일 입출력 (8장)
2. 기능이 명확하여 짧은 기간 안에 완성도를 높이기 쉽다.
3. 데이터가 단순(날짜, 금액, 분류, 메모)하여 설계와 구현에 집중할 수 있다.

짧은 개발 기간을 고려하여 외부 라이브러리나 데이터베이스 없이 자바 표준 라이브러리만
사용하는 콘솔 프로그램으로 범위를 정하였다.

---

## 2. 관련 연구

이 프로젝트를 설계하기 전에 다음과 같은 기존 사례와 자료를 참고하였다.

1. 기존 가계부 애플리케이션
   - 스마트폰 가계부 앱은 그래픽 화면과 클라우드 동기화를 제공하지만,
     대부분 GUI 프레임워크와 데이터베이스가 필요하다.
   - 본 프로젝트는 이러한 기능 중 "기록, 분류, 집계"라는 핵심 기능만 콘솔에서 구현하였다.

2. 교재 및 강의 자료
   - 『명품 JAVA Programming』 교재의 7장(컬렉션)과 8장(입출력)을 참고하여
     ArrayList와 파일 입출력을 구현하였다.
   - 강의 자료 3주차(입력), 9~11주차(클래스와 객체), 13주차(예외 처리, 컬렉션)의
     내용을 기반으로 코드를 작성하였다.

3. Java 표준 API 문서
   - 날짜 처리를 위해 `java.time.LocalDate`,
     금액 처리를 위해 `java.math.BigDecimal`의 사용법을 참고하였다.

기존 사례와의 차이는 다음과 같다.

- 외부 라이브러리 없이 JDK 표준 라이브러리만 사용한다.
- 데이터를 로컬 텍스트 파일에 저장하여 서버나 DB가 필요 없다.
- 콘솔 기반이므로 실행 환경의 제약이 적다.

---

## 3. 프로그램의 설계

### 3.1 전체 구조

프로그램은 역할에 따라 다음 네 부분으로 나누었다.

| 계층 | 클래스 | 역할 |
| --- | --- | --- |
| 실행 진입 | `Main` | 프로그램 시작, `ConsoleUI` 실행 |
| 화면 | `ConsoleUI` | 메뉴 출력, 사용자 선택에 따라 기능 호출 |
| 입력 검증 | `InputValidator` | 키보드 입력을 읽고 형식 검사, 잘못된 입력은 재입력 |
| 업무 로직 | `ExpenseManager` | 기록 목록 보관, 추가/삭제/수정/조회/정렬/필터 |
| 통계 | `Statistics` | 지정한 연월의 총 지출과 분류별 합계 계산 |
| 저장 | `FileStorage` | 텍스트 파일 읽기/쓰기 |
| 데이터 | `Expense`, `Category` | 기록 한 건, 소비 분류(7종) |

호출 흐름은 다음과 같다.

```
Main → ConsoleUI → ExpenseManager → FileStorage
                 ↘ Statistics
```

`ConsoleUI`는 데이터를 직접 다루지 않고, 반드시 `ExpenseManager`를 통해 접근한다.
이렇게 나눈 이유는 화면 코드와 데이터 처리 코드를 분리하여 수정 범위를 줄이기 위해서이다.

### 3.2 데이터 모델

`Expense` 클래스는 소비 기록 한 건을 표현한다.

| 필드 | 타입 | 설명 |
| --- | --- | --- |
| id | int | 기록 번호 (자동 부여) |
| date | LocalDate | 소비 날짜 |
| amount | BigDecimal | 금액 |
| category | Category | 분류 |
| note | String | 메모 |

`Category`는 7종의 분류를 가지는 열거형(enum)이다.
`FOOD(식비)`, `TRANSPORT(교통)`, `HOUSING(주거·통신)`, `SHOPPING(쇼핑)`,
`HEALTH(의료·건강)`, `LEISURE(문화·여가)`, `OTHER(기타)`.

분류를 문자열 대신 enum으로 정의한 이유는 오타로 인한 오류를 컴파일 단계에서
막을 수 있기 때문이다.

### 3.3 저장 형식

기록은 `data/expenses.txt` 파일에 한 줄에 한 건씩 저장한다.

```
id|날짜|금액|분류|메모
예: 1|2026-12-09|8500.00|FOOD|점심 식사
```

필드를 구분할 때 `|` 문자를 사용하며, 메모에 `|`가 들어가지 않도록 하였다.

### 3.4 메뉴 구성

```
 1. 소비 기록 추가
 2. 소비 기록 삭제
 3. 소비 기록 수정
 4. 소비 기록 조회
 5. 카테고리 보기
 6. 월별 통계
 7. 정렬 및 필터
 0. 종료
```

### 3.5 입력 검증 설계

모든 입력은 `InputValidator`를 통과한다.
숫자, 날짜, 분류 번호는 `while` 반복문과 `try-catch`를 사용하여
형식이 올바를 때까지 다시 입력받는다.
이를 통해 잘못된 입력으로 프로그램이 종료되는 것을 막는다.

---

## 4. 프로그램의 구현

### 4.1 금액 처리: double 대신 BigDecimal

금액을 `double`로 저장하면 2진 부동소수점의 한계로 오차가 발생한다.
예를 들어 `0.1 + 0.2`의 결과는 `0.3`이 아니라 `0.30000000000000004`가 된다.
이러한 오차가 누적되면 합계가 실제와 달라질 수 있으므로, 금액은 `BigDecimal`로 처리하였다.

```java
private BigDecimal amount;

this.amount = amount.setScale(2, RoundingMode.HALF_UP);
```

`setScale(2, RoundingMode.HALF_UP)`은 금액을 항상 소수 둘째 자리까지
반올림하여 저장한다. 따라서 생성자와 setter 어느 쪽으로 값이 들어와도
금액의 형식이 일정하게 유지된다.

또한 `BigDecimal`은 값이 변하지 않는(immutable) 객체이므로,
합계를 계산할 때는 `total = total.add(amount)`처럼 결과를 다시 대입해야 한다.
비교할 때는 `equals()` 대신 `compareTo()`를 사용한다.

### 4.2 날짜 처리: Calendar 대신 LocalDate

강의에서 다룬 `Calendar`는 월을 0부터 시작하므로(12월 = 11),
입력과 출력에서 실수가 생기기 쉽다. 본 프로그램은 날짜를
`yyyy-MM-dd` 형식의 문자열로 입력받아 `LocalDate`로 변환하였다.

```java
LocalDate date = LocalDate.parse(text, DATE_FORMAT);
```

`LocalDate`는 월이 1~12로 표현되고, `getYear()`, `getMonthValue()`로
연월을 쉽게 얻을 수 있어 월별 통계와 필터 구현이 단순해졌다.

### 4.3 분류: enum

분류를 문자열로 관리하면 "식비"와 "식비 "처럼 보이지 않는 차이로
통계가 어긋날 수 있다. 이를 막기 위해 7종의 분류를 `enum`으로 정의하고,
각 상수에 화면 표시용 한글 이름을 두었다.

```java
FOOD("식비"), TRANSPORT("교통"), ... OTHER("기타");

private final String label;
Category(String label) { this.label = label; }
public String getLabel() { return label; }
```

코드에서는 `Category.FOOD`처럼 안전하게 사용하고,
화면에는 `getLabel()`로 한글 이름을 출력한다.

### 4.4 입력 검증

모든 입력은 `InputValidator` 클래스를 통과한다. 각 메서드는
`while(true)`와 `try-catch`를 사용하여 올바른 값이 들어올 때까지 반복한다.

```java
public BigDecimal readAmount() {
    while (true) {
        String text = readLine("금액: ");
        try {
            BigDecimal amount = new BigDecimal(text);
            if (amount.compareTo(BigDecimal.ZERO) > 0) return amount;
            System.out.println("금액은 0보다 커야 합니다.");
        } catch (NumberFormatException e) {
            System.out.println("숫자 형식이 아닙니다.");
        }
    }
}
```

이 구조 덕분에 사용자가 문자나 음수를 입력해도 프로그램이 종료되지 않는다.

### 4.5 목록 관리와 정렬

기록은 `ArrayList<Expense>`에 보관한다. 크기가 자동으로 늘어나고
삽입·삭제가 간단하기 때문이다.

정렬은 `Collections.sort()`와 `Comparator`를 사용하였다.

```java
List<Expense> copy = new ArrayList<>(expenses);
Collections.sort(copy, new Comparator<Expense>() {
    public int compare(Expense a, Expense b) {
        return a.getDate().compareTo(b.getDate());
    }
});
```

정렬하기 전에 목록을 복사하는 이유는, 화면에 보여주는 순서만 바꾸고
저장된 원본 데이터의 순서는 유지하기 위해서이다.
`compare()`는 음수를 반환하면 첫 번째 인자가 앞에, 양수를 반환하면
두 번째 인자가 앞에 오도록 정렬된다.

### 4.6 파일 저장과 불러오기

기록은 `data/expenses.txt`에 한 줄에 한 건씩 저장한다.
필드는 `|`로 구분한다.

```java
writer = new FileWriter(file);
for (Expense expense : expenses) {
    writer.write(expense.getId() + "|" + expense.getDate() + "|"
            + expense.getAmount().toPlainString() + "|"
            + expense.getCategory().name() + "|" + expense.getNote() + "\n");
}
```

불러올 때는 `BufferedReader.readLine()`으로 한 줄씩 읽고
`String.split()`으로 분리한 뒤 `Expense` 객체로 복원한다.
파일이 없으면 빈 목록을 반환하여 첫 실행에서도 오류가 나지 않게 하였다.
스트림은 `finally` 블록에서 반드시 닫는다.
파일 입출력 중 예외가 발생해도 자원이 남지 않도록 하기 위해서이다.

### 4.7 통계

`Statistics` 클래스는 지정한 연월의 기록만 골라
총 지출, 건수, 분류별 합계를 계산한다.
금액 합계는 `BigDecimal.add()`로 누적하고, 분류별 합계는
`Category.values()`의 순서와 같은 배열에 저장하여 계산하였다.

---

## 5. 프로그램의 동작과 결과

### 5.1 실행 화면

프로그램을 실행하면 메인 메뉴가 출력되고, 번호를 입력하면 해당 기능이 실행된다. (그림 1)

![메인 메뉴](../screenshots/menu.png)

기록을 추가하면 날짜, 금액, 분류, 메모를 차례로 입력받는다. (그림 2)

![기록 추가](../screenshots/add.png)

저장된 기록은 번호, 날짜, 금액, 분류, 메모 순서로 출력된다. (그림 3)

![기록 목록](../screenshots/list.png)

월별 통계를 선택하면 총 지출, 기록 수, 분류별 합계가 출력된다. (그림 4)

![월별 통계](../screenshots/statistics.png)

### 5.2 기능별 구현 결과

| 요구 기능 | 구현 방법 | 결과 |
| --- | --- | --- |
| 소비 기록 추가 | `ExpenseManager.add()` | 정상 |
| 소비 기록 삭제 | `ExpenseManager.delete()` | 정상 |
| 소비 기록 수정 | `ExpenseManager.update()` | 정상 |
| 소비 기록 조회 | `ExpenseManager.getAll()` | 정상 |
| 분류 관리 | `Category` enum (7종) | 정상 |
| 월별 통계 | `Statistics.printMonthly()` | 정상 |
| 정렬 | `Collections.sort()` + `Comparator` | 정상 |
| 필터 | 분류별 / 월별 조회 | 정상 |
| 입력 검증 | `InputValidator` | 정상 |
| 파일 저장 | `FileStorage.save()` / `load()` | 정상 |

### 5.3 테스트 결과

| 번호 | 입력 | 기대 결과 | 실제 결과 |
| --- | --- | --- | --- |
| 1 | 날짜 `2026-12-09`, 금액 `8500` | 저장되고 목록에 표시됨 | 통과 |
| 2 | 금액 `abc` | 오류 메시지 후 재입력 | 통과 |
| 3 | 금액 `-100` | "0보다 커야 합니다" 후 재입력 | 통과 |
| 4 | 날짜 `2026/12/09` | 형식 오류 메시지 후 재입력 | 통과 |
| 5 | 메뉴에 `9` 입력 | 범위 안내 후 재입력 | 통과 |
| 6 | 없는 번호 삭제 | "해당 번호의 기록이 없습니다" | 통과 |
| 7 | 프로그램 종료 후 재실행 | 저장된 기록 유지 | 통과 |
| 8 | 월별 통계 `2026` `12` | 총 지출과 분류별 합계 출력 | 통과 |

---

## 6. 결과 분석 및 토의

### 6.1 잘된 점

1. 요구한 10가지 기능을 모두 구현하였고, 입력 검증을 통해
   잘못된 입력에도 프로그램이 종료되지 않는다.
2. 금액을 `BigDecimal`로 처리하여 합계의 오차를 없앴다.
3. 화면, 검증, 업무 로직, 저장을 클래스로 분리하여
   기능을 추가할 때 수정 범위가 작다.
4. 프로그램을 종료해도 데이터가 파일에 남아 다음 실행에서 그대로 사용할 수 있다.

### 6.2 한계

1. 콘솔 환경이므로 그래프나 표 형태의 시각화는 제공하지 못한다.
2. 단일 사용자만 가정하고 있어 여러 사람의 데이터를 구분하지 못한다.
3. 파일이 손상되었을 때 복구 기능이 없다.
4. 정렬할 때마다 목록을 복사하므로 데이터가 매우 많아지면 비효율적이다.
5. 분류가 7종으로 고정되어 사용자가 새 분류를 추가할 수 없다.

### 6.3 개선 방향

1. Swing을 이용한 GUI로 전환 (강의 9~11주차 내용)
2. JDBC와 데이터베이스를 사용하여 다중 사용자 지원 (16장 내용)
3. 월별 추이를 그래프로 표시
4. 예산 설정 및 초과 알림 기능
5. CSV 형식으로 내보내기

### 6.4 배운 점

이 프로젝트를 통해 클래스 설계, 컬렉션, 예외 처리, 파일 입출력을
하나의 프로그램으로 통합하는 경험을 하였다.
특히 금액과 날짜처럼 오차나 혼동이 생기기 쉬운 데이터는
자료형 선택 단계에서부터 주의해야 한다는 점을 배웠다.

---

## 7. 참고문헌

1. 황기태, 『명품 JAVA Programming』, 생능출판.
2. 자바프로그래밍 강의 자료 (2026학년도 2학기, 1~8주차).
3. Oracle, "Java SE 17 API Documentation - java.time.LocalDate",
   https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/time/LocalDate.html
4. Oracle, "Java SE 17 API Documentation - java.math.BigDecimal",
   https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/math/BigDecimal.html
5. Oracle, "Java SE 17 API Documentation - java.util.ArrayList",
   https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/ArrayList.html

※ 학습 보조 도구 사용에 대한 안내
개념 이해와 오류 해결 과정에서 AI 도구를 보조적으로 활용하였으며,
프로그램의 모든 코드는 본인이 직접 작성하고 내용을 이해한 뒤 사용하였다.
외부에서 가져온 코드는 사용하지 않았으며, 참고한 자료는 위에 기재하였다.

---

## 8. 부록

### 8.1 소스 코드 위치

| 파일 | 역할 |
| --- | --- |
| `src/expense/Main.java` | 프로그램 진입점 |
| `src/expense/ConsoleUI.java` | 메뉴와 화면 출력 |
| `src/expense/InputValidator.java` | 입력 검증 |
| `src/expense/ExpenseManager.java` | 기록 관리 (추가/삭제/수정/조회/정렬/필터) |
| `src/expense/Expense.java` | 소비 기록 한 건 |
| `src/expense/Category.java` | 분류 7종 (enum) |
| `src/expense/Statistics.java` | 월별 통계 |
| `src/expense/FileStorage.java` | 파일 저장/불러오기 |

### 8.2 실행 방법

1. Eclipse에서 프로젝트를 import 한다.
2. `src/expense/Main.java`를 실행한다.
3. 콘솔에 메인 메뉴가 출력되면 번호를 입력한다.

### 8.3 데이터 파일

- 경로: `data/expenses.txt`
- 형식: `id|날짜|금액|분류|메모` (한 줄에 한 건)
- 프로그램을 종료해도 데이터가 유지된다.

### 8.4 첨부 자료

- 실행 화면: `screenshots/menu.png`, `add.png`, `list.png`, `statistics.png`
