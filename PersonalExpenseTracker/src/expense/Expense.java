package expense;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
/**
 * 소비 기록 한 건을 나타내는 클래스.
 * 날짜는 LocalDate, 금액은 BigDecimal로 저장하여 오차와 월 계산 오류를 막는다.
 */
public class Expense {
	  /** 화면 출력용 날짜 형식 (2026-12-07). */
	private static final DateTimeFormatter DATE_FORMAT =
			DateTimeFormatter.ofPattern("yyyy-MM-dd");
	
	private int id;
	private LocalDate date;
	private BigDecimal amount;
	private Category category;
	private String note;

public Expense(int id, LocalDate date, BigDecimal amount, Category category, String note) {
	this.id = id;
	this.date = date;
	this.amount = amount.setScale(2, RoundingMode.HALF_UP);
	this.category = category;
    this.note = note;
}

public int getId() {
	return id;
}

public LocalDate getDate() {
	return date;
}

public BigDecimal getAmount() {
	return amount;
}

public Category getCategory() {
	return category;
}
public String getNote() {
	return note;
}
public void setAmount(BigDecimal amount) {
	this.amount = amount.setScale(2, RoundingMode.HALF_UP);
}
public void setCategory(Category category) {
	this.category = category;
}
public void setNote(String note) {
    this.note = note;
}

@Override
public String toString() {
    return id + " | " + date.format(DATE_FORMAT) + " | "
            + amount.toPlainString() + "원 | "
            + category.getLabel() + " | " + note;
}
}

