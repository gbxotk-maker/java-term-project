# Personal Expense Tracker

자바(Java 17)로 구현한 개인 소비 기록 관리 및 통계 콘솔 프로그램입니다.

## 프로젝트 정보

| 항목 | 내용 |
| --- | --- |
| 과목 | 자바프로그래밍 (2026학년도 2학기) |
| 주제 | 개인 소비 기록 관리 시스템 |
| 개발 환경 | Java 17, Eclipse, Windows |
| 현재 상태 | 완성 |

## 주요 기능

1. 소비 기록 추가 / 삭제 / 수정 / 조회
2. 소비 카테고리 분류 (7종 고정)
3. 월별 소비 통계 (총 지출, 건수, 분류별 합계)
4. 소비 기록 정렬 (날짜순, 금액순) 및 필터 (분류별, 월별)
5. 입력값 검증 (숫자, 날짜, 범위)
6. 로컬 파일 저장 (`data/expenses.txt`)

## 실행 방법

1. Eclipse에서 이 저장소를 import 합니다.
2. `PersonalExpenseTracker/src/expense/Main.java` 를 실행합니다.
3. 콘솔에 메뉴가 출력되면 번호를 입력합니다.

## 디렉터리 구조

```
PersonalExpenseTracker/
├─ src/expense/     Java 소스 코드
├─ data/            저장 데이터 (expenses.txt)
├─ docs/            보고서 및 개발 일지
└─ screenshots/     실행 화면
```

## 개발 도구 및 참고

- 교재: 명품 JAVA Programming, 1~8장
- 강의 자료: 1~8주차 강의 슬라이드
- API 문서: Oracle Java SE 17 API Documentation
- 학습 보조: 개념 이해와 오류 해결을 위해 AI 도구를 보조적으로 활용하였으며,
  모든 코드는 본인이 직접 작성하고 내용을 이해한 뒤 구현하였습니다.

## 보고서

최종 보고서는 `PersonalExpenseTracker/docs/report.md` 에 있습니다.
