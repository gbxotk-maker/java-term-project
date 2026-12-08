package expense;

/**
 * 소비 카테고리. 7가지로 고정하며, 각 카테고리는 화면에 표시할 한글 이름을 가진다.
 * (고정된 값만 사용하므로 문자열 대신 enum을 사용해 오타로 인한 오류를 막는다.)
 */
public enum Category {
	FOOD("식비"),
    TRANSPORT("교통"),
    HOUSING("주거·통신"),
    SHOPPING("쇼핑"),
    HEALTH("의료·건강"),
    LEISURE("문화·여가"),
    OTHER("기타");
	
	private final String label;
	
	Category(String label) {
		this.label = label;
	}
	public String getLabel() {
		return label;
	}
}
