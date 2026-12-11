package expense;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * 콘솔 화면을 담당하는 클래스.
 * 메뉴를 출력하고, 사용자가 선택한 기능을 ExpenseManager와 Statistics에 요청한다.
 * 데이터를 직접 처리하지 않고 업무 로직 클래스에 위임한다.
 */
public class ConsoleUI {

    private final ExpenseManager manager = new ExpenseManager();
    private final InputValidator input = new InputValidator();

    /**
     * 프로그램 전체 흐름을 실행한다.
     * 메뉴를 반복해서 보여주고, 0번(종료)을 선택하면 반복을 끝낸다.
     */
    public void run() {
        System.out.println("======================================");
        System.out.println("     Personal Expense Tracker");
        System.out.println("     개인 소비 기록 관리 시스템");
        System.out.println("======================================");

        while (true) {
            printMenu();
            int choice = input.readMenuNumber(0, 7);
            switch (choice) {
                case 1:
                    addExpense();
                    break;
                case 2:
                    deleteExpense();
                    break;
                case 3:
                    updateExpense();
                    break;
                case 4:
                    showAll();
                    break;
                case 5:
                    showCategories();
                    break;
                case 6:
                    statistics();
                    break;
                case 7:
                    sortAndFilter();
                    break;
                case 0:
                    System.out.println("프로그램을 종료합니다.");
                    return;
                default:
                    break;
            }
        }
    }

    /** 메인 메뉴를 출력한다. */
    private void printMenu() {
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
    }

    /** [1] 날짜, 금액, 분류, 메모를 입력받아 기록을 추가한다. */
    private void addExpense() {
        LocalDate date = input.readDate();
        BigDecimal amount = input.readAmount();
        Category category = input.readCategory();
        String note = input.readNote();
        manager.add(date, amount, category, note);
        System.out.println("저장되었습니다.");
    }

    /** [2] 번호를 입력받아 해당 기록을 삭제한다. */
    private void deleteExpense() {
        int id = input.readId();
        if (manager.delete(id)) {
            System.out.println("삭제되었습니다.");
        } else {
            System.out.println("해당 번호의 기록이 없습니다.");
        }
    }

    /** [3] 번호로 기록을 찾은 뒤 금액, 분류, 메모를 수정한다. */
    private void updateExpense() {
        int id = input.readId();
        Expense expense = manager.findById(id);
        if (expense == null) {
            System.out.println("해당 번호의 기록이 없습니다.");
            return;
        }
        System.out.println("현재 기록: " + expense);
        BigDecimal amount = input.readAmount();
        Category category = input.readCategory();
        String note = input.readNote();
        manager.update(id, amount, category, note);
        System.out.println("수정되었습니다.");
    }

    /** [4] 저장된 모든 기록을 출력한다. */
    private void showAll() {
        if (manager.isEmpty()) {
            System.out.println("기록이 없습니다.");
            return;
        }
        for (Expense expense : manager.getAll()) {
            System.out.println(expense);
        }
    }

    /** [5] 사용 가능한 7개 분류를 출력한다. */
    private void showCategories() {
        for (Category category : Category.values()) {
            System.out.println("- " + category.getLabel());
        }
    }

    /** [6] 연월을 입력받아 해당 월의 통계를 출력한다. */
    private void statistics() {
        int year = input.readInt("연도: ", 2000, 2100);
        int month = input.readInt("월: ", 1, 12);
        Statistics.printMonthly(manager.getAll(), year, month);
    }

    /** [7] 정렬 방식 또는 필터 조건을 선택받아 결과를 출력한다. */
    private void sortAndFilter() {
        System.out.println(" 1. 날짜순 정렬");
        System.out.println(" 2. 금액순 정렬");
        System.out.println(" 3. 카테고리별 보기");
        System.out.println(" 4. 월별 보기");
        int choice = input.readMenuNumber(1, 4);

        List<Expense> result;
        if (choice == 1) {
            result = manager.sortedByDate();
        } else if (choice == 2) {
            result = manager.sortedByAmount();
        } else if (choice == 3) {
            result = manager.findByCategory(input.readCategory());
        } else {
            int year = input.readInt("연도: ", 2000, 2100);
            int month = input.readInt("월: ", 1, 12);
            result = manager.findByMonth(year, month);
        }

        if (result.isEmpty()) {
            System.out.println("해당하는 기록이 없습니다.");
            return;
        }
        for (Expense expense : result) {
            System.out.println(expense);
        }
    }
}
