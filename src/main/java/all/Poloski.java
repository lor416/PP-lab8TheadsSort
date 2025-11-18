package all;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Poloski {
    private List<Integer> mas;

    public Poloski(List<Integer> mas) {
        this.mas = mas;
    }

    public List<Integer> getMas() {
        return mas;
    }

    public static List<Integer> readFromFile(String inputFile) throws IOException {
        try {
            String content = new String(Files.readAllBytes(Paths.get(inputFile)));
            String[] numberStrings = content.trim().split("\\s+");

            List<Integer> numbers = new ArrayList<>();
            for (String numStr : numberStrings) {
                if (!numStr.isEmpty()) {
                    numbers.add(Integer.parseInt(numStr));
                }
            }

            return numbers;
        } catch (Exception e) {
            throw new IOException("Ошибка чтения или парсинга файла: " + e.getMessage());
        }
    }
}