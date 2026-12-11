package expense;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * 소비 기록을 텍스트 파일(data/expenses.txt)에 저장하고 불러오는 클래스.
 * 한 줄에 한 건씩 "id|날짜|금액|카테고리|메모" 형식으로 기록한다.
 */
public class FileStorage {

    private static final String FILE_PATH = "data/expenses.txt";

    public void save(List<Expense> expenses) {
        FileWriter writer = null;
        try {
            File file = new File(FILE_PATH);
            file.getParentFile().mkdirs();
            writer = new FileWriter(file);
            for (Expense expense : expenses) {
                writer.write(expense.getId() + "|"
                        + expense.getDate() + "|"
                        + expense.getAmount().toPlainString() + "|"
                        + expense.getCategory().name() + "|"
                        + expense.getNote() + "\n");
            }
        } catch (IOException e) {
            System.out.println("파일 저장 실패: " + e.getMessage());
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                    // 무시
                }
            }
        }
    }

    public List<Expense> load() {
        List<Expense> result = new ArrayList<>();
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return result;
        }
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(file));
            String line = reader.readLine();
            while (line != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 5) {
                    int id = Integer.parseInt(parts[0]);
                    LocalDate date = LocalDate.parse(parts[1]);
                    BigDecimal amount = new BigDecimal(parts[2]);
                    Category category = Category.valueOf(parts[3]);
                    result.add(new Expense(id, date, amount, category, parts[4]));
                }
                line = reader.readLine();
            }
        } catch (IOException | RuntimeException e) {
            System.out.println("파일 읽기 실패: " + e.getMessage());
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    // 무시
                }
            }
        }
        return result;
    }
}