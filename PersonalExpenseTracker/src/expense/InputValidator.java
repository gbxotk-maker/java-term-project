package expense;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * 사용자 입력을 읽고 형식이 올바른지 검사하는 클래스.
 * 잘못된 값이 들어오면 안내 메시지를 출력하고 다시 입력받는다.
 */
public class InputValidator {
	
	private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd");
	
	private final Scanner scanner = new Scanner(System.in);

    /** 안내 문구를 출력하고 한 줄을 읽는다. */
    private String readLine(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    /** 0~2 사이의 메뉴 번호를 읽는다. */
    public int readMenuNumber(int min, int max) {
        while (true) {
            String text = readLine("선택: ");
            try {
                int number = Integer.parseInt(text);
                if (number >= min && number <= max) {
                    return number;
                }
            } catch (NumberFormatException e) {
                // 아래 안내 문구로 처리한다.
            }
            System.out.println("잘못된 입력입니다. " + min + "~" + max + " 사이의 숫자를 입력하세요.");
        }
    }

    /** 금액을 읽는다. 0보다 큰 값만 허용한다. */
    public BigDecimal readAmount() {
        while (true) {
            String text = readLine("금액: ");
            try {
                BigDecimal amount = new BigDecimal(text);
                if (amount.compareTo(BigDecimal.ZERO) > 0) {
                    return amount;
                }
                System.out.println("금액은 0보다 커야 합니다.");
            } catch (NumberFormatException e) {
                System.out.println("숫자 형식이 아닙니다. 예: 8500 또는 8500.50");
            }
        }
    }

    /** 날짜(yyyy-MM-dd)를 읽는다. */
    public LocalDate readDate() {
        while (true) {
            String text = readLine("날짜(yyyy-MM-dd): ");
            try {
                return LocalDate.parse(text, DATE_FORMAT);
            } catch (DateTimeParseException e) {
                System.out.println("날짜 형식이 올바르지 않습니다. 예: 2026-12-09");
            }
        }
    }

    /** 카테고리를 번호로 선택받는다. */
    public Category readCategory() {
        Category[] values = Category.values();
        while (true) {
            System.out.println("카테고리: 1.식비 2.교통 3.주거·통신 4.쇼핑 5.의료·건강 6.문화·여가 7.기타");
            String text = readLine("번호: ");
            try {
                int number = Integer.parseInt(text);
                if (number >= 1 && number <= values.length) {
                    return values[number - 1];
                }
            } catch (NumberFormatException e) {
                // 아래 안내 문구로 처리한다.
            }
            System.out.println("1~" + values.length + " 사이의 번호를 입력하세요.");
        }
    }

    /** 메모를 읽는다. 빈 값은 허용하지 않는다. */
    public String readNote() {
        while (true) {
            String note = readLine("메모: ");
            if (!note.isEmpty()) {
                return note;
            }
            System.out.println("메모를 입력하세요.");
        }
    }
    /** 기록 번호(id)를 읽는다. */
    /** 기록 번호(id)를 읽는다. */
    public int readId() {
        while (true) {
            String text = readLine("번호(id): ");
            try {
                return Integer.parseInt(text);
            } catch (NumberFormatException e) {
                System.out.println("숫자를 입력하세요.");
            }
        }
    }

    /** 범위가 있는 정수를 읽는다. */
    public int readInt(String message, int min, int max) {
        while (true) {
            String text = readLine(message);
            try {
                int number = Integer.parseInt(text);
                if (number >= min && number <= max) {
                    return number;
                }
            } catch (NumberFormatException e) {
                // 아래 안내로 처리
            }
            System.out.println(min + "~" + max + " 사이의 숫자를 입력하세요.");
        }
    }
}