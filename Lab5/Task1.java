import java.io.*;
import java.util.*;

public class Task1 {

    public static ResultData findLineWithMaxWords(String inputFile) throws IOException {
        ResultData result = new ResultData("Завдання 1: рядок з максимальною кількістю слів");
        result.setInputFile(inputFile);

        int maxWords = -1;
        String bestLine = "";
        int lineNumber = 0;
        int bestLineNumber = -1;

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                lineNumber++;
                String[] words = line.trim().split("\\s+");
                int count = line.trim().isEmpty() ? 0 : words.length;
                if (count > maxWords) {
                    maxWords = count;
                    bestLine = line;
                    bestLineNumber = lineNumber;
                }
            }
        }

        result.getLines().add("Рядок №" + bestLineNumber + " (слів: " + maxWords + "):");
        result.getLines().add(bestLine);
        return result;
    }
}
