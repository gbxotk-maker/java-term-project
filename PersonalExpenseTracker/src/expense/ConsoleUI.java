package expense;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ConsoleUI {

    private final ExpenseManager manager = new ExpenseManager();
    private final InputValidator input = new InputValidator();

    public void run() {
        while (true) {
            System.out.println();
            System.out.println("1. 추가   2. 목록   0. 종료");
            int choice = input.readMenuNumber(0, 2);

            if (choice == 1) {
                addExpense();
            } else if (choice == 2) {
                showAll();
            } else {
                return;
            }
        }
    }

    private void addExpense() {
        LocalDate date = input.readDate();
        BigDecimal amount = input.readAmount();
        Category category = input.readCategory();
        String note = input.readNote();

        manager.add(date, amount, category, note);
        System.out.println("저장되었습니다.");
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
}