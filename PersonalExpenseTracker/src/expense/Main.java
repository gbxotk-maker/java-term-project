package expense;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Personal Expense Tracker의 프로그램 진입점.
 * 0단계: 환영 메시지와 메인 메뉴만 출력하며, 업무 로직은 포함하지 않는다.
 */
public class Main {
	
	public static void main(String[] args) {
		System.out.println("======================================");
		System.out.println("     Personal Expense Trakcer");
		System.out.println("     개인 소비 기록 관리 시스템");
		System.out.println("======================================");
		printMenu();
        // 임시 테스트 코드 (P2에서 삭제 예정)
        Expense e1 = new Expense(1, LocalDate.of(2026, 12, 7),
                new BigDecimal("8500"), Category.FOOD, "점심 식사");
        Expense e2 = new Expense(2, LocalDate.of(2026, 12, 8),
                new BigDecimal("1200.5"), Category.TRANSPORT, "버스");
        System.out.println(e1);
        System.out.println(e2);
		System.out.println("※ 현재 개발 중입니다. 기능은 단계별로 추가됩니다.");
    }
	/** 메인 메뉴를 출력한다. 각 항목은 README의 기능 목록과 대응한다. */
	private static void printMenu() {
		System.out.println();
        System.out.println("------------- 메인 메뉴 -------------");
        System.out.println(" 1. 소비 기록 추가");
        System.out.println(" 2. 소비 기록 삭제");
        System.out.println(" 3. 소비 기록 수정");
        System.out.println(" 4. 소비 기록 조회");
        System.out.println(" 5. 카테고리 보기");
        System.out.println(" 6. 월별 통계");
        System.out.println(" 7. 정렬 및 필터");
        System.out.println(" 0. 종료");
        System.out.println("-----------------------------------");
        System.out.print("선택: ");
	}
}