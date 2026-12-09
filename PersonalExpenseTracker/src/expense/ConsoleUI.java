package expense;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Scanner;

public class ConsoleUI {
	
	private final ExpenseManager manager = new ExpenseManager();
    private final Scanner scanner = new Scanner(System.in);

    public void run() {
        while (true) {
            System.out.println();
            System.out.println("1. 추가   2. 목록   0. 종료");
            System.out.print("선택: ");
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                addExpense();
            } else if (choice.equals("2")) {
                showAll();
            } else if (choice.equals("0")) {
                return;
            } else {
                System.out.println("잘못된 입력입니다.");
            }
        }
    }

    private void addExpense() {
        System.out.print("날짜(yyyy-MM-dd): ");
        String dateText = scanner.nextLine();
        LocalDate date = LocalDate.parse(dateText);

        System.out.print("금액: ");
        String amountText = scanner.nextLine();
        BigDecimal amount = new BigDecimal(amountText);

        System.out.println("카테고리: 1.식비 2.교통 3.주거·통신 4.쇼핑 5.의료·건강 6.문화·여가 7.기타");
        System.out.print("번호: ");
        String categoryText = scanner.nextLine();
        int categoryNumber = Integer.parseInt(categoryText);
        Category category = Category.values()[categoryNumber - 1];

        System.out.print("메모: ");
        String note = scanner.nextLine();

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