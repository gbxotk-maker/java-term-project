package expense;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * 소비 기록들을 보관하는 클래스.
 */
public class ExpenseManager {

	private final List<Expense> expenses = new ArrayList<>();
	private int nextId = 1;
	/** 새로운 기록을 추가한다. 번호는 자동으로 부여된다. */
	public void add(LocalDate date, BigDecimal amount, Category category, String note) {
        Expense expense = new Expense(nextId, date, amount, category, note);
        expenses.add(expense);
        nextId++;
    }
	
	/** 모든 기록을 돌려준다. */
    public List<Expense> getAll() {
        return expenses;
    }

    /** 기록이 하나도 없는지 확인한다. */
    public boolean isEmpty() {
        return expenses.isEmpty();
    }
}