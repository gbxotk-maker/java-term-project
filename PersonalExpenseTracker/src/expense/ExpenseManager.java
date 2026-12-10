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
    /** id로 한 건을 찾는다. 없으면 null. */
    public Expense findById(int id) {
        for (Expense expense : expenses) {
            if (expense.getId() == id) {
                return expense;
            }
        }
        return null;
    }

    /** id에 해당하는 기록을 삭제한다. */
    public boolean delete(int id) {
        Expense expense = findById(id);
        if (expense == null) {
            return false;
        }
        expenses.remove(expense);
        return true;
    }

    /** 금액, 카테고리, 메모를 수정한다. */
    public boolean update(int id, BigDecimal amount, Category category, String note) {
        Expense expense = findById(id);
        if (expense == null) {
            return false;
        }
        expense.setAmount(amount);
        expense.setCategory(category);
        expense.setNote(note);
        return true;
    }
}