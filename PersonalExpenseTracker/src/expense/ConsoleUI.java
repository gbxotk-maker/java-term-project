package expense;

import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDate;

public class ConsoleUI {

    private final ExpenseManager manager = new ExpenseManager();
    private final InputValidator input = new InputValidator();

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

    private void addExpense() {
        LocalDate date = input.readDate();
        BigDecimal amount = input.readAmount();
        Category category = input.readCategory();
        String note = input.readNote();
        manager.add(date, amount, category, note);
        System.out.println("저장되었습니다.");
    }

    private void deleteExpense() {
        int id = input.readId();
        if (manager.delete(id)) {
            System.out.println("삭제되었습니다.");
        } else {
            System.out.println("해당 번호의 기록이 없습니다.");
        }
    }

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

    private void showAll() {
        if (manager.isEmpty()) {
            System.out.println("기록이 없습니다.");
            return;
        }
        for (Expense expense : manager.getAll()) {
            System.out.println(expense);
        }
    }

    private void showCategories() {
        for (Category category : Category.values()) {
            System.out.println("- " + category.getLabel());
        }
    }

    private void statistics() {
        int year = input.readInt("연도: ", 2000, 2100);
        int month = input.readInt("월: ", 1, 12);
        Statistics.printMonthly(manager.getAll(), year, month);
    }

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