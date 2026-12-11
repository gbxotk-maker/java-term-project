package expense;

import java.math.BigDecimal;
import java.util.List;

/**
 * 지정한 연월의 소비 통계를 계산하고 출력하는 클래스.
 */
public class Statistics {

    public static void printMonthly(List<Expense> expenses, int year, int month) {
        Category[] categories = Category.values();
        BigDecimal[] sums = new BigDecimal[categories.length];
        for (int i = 0; i < sums.length; i++) {
            sums[i] = BigDecimal.ZERO;
        }

        BigDecimal total = BigDecimal.ZERO;
        int count = 0;

        for (Expense expense : expenses) {
            if (expense.getDate().getYear() == year
                    && expense.getDate().getMonthValue() == month) {
                total = total.add(expense.getAmount());
                count++;
                int index = expense.getCategory().ordinal();
                sums[index] = sums[index].add(expense.getAmount());
            }
        }

        System.out.println();
        System.out.println("===== " + year + "년 " + month + "월 통계 =====");
        if (count == 0) {
            System.out.println("해당 월의 기록이 없습니다.");
            return;
        }
        System.out.println("총 지출: " + total.toPlainString() + "원");
        System.out.println("기록 수: " + count + "건");
        System.out.println("--- 카테고리별 ---");
        for (int i = 0; i < categories.length; i++) {
            if (sums[i].compareTo(BigDecimal.ZERO) > 0) {
                System.out.println(categories[i].getLabel() + ": " + sums[i].toPlainString() + "원");
            }
        }
    }
}