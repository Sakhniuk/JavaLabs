import java.io.Serializable;
import java.util.*;

public class ResultData implements Serializable {
    private static final long serialVersionUID = 1L;

    private String taskName;
    private String inputFile;
    private List<String> lines = new ArrayList<>();
    private Map<String, Integer> statistics = new LinkedHashMap<>();

    public ResultData(String taskName) {
        this.taskName = taskName;
    }

    public String getTaskName() { return taskName; }
    public void setTaskName(String taskName) { this.taskName = taskName; }

    public String getInputFile() { return inputFile; }
    public void setInputFile(String inputFile) { this.inputFile = inputFile; }

    public List<String> getLines() { return lines; }
    public Map<String, Integer> getStatistics() { return statistics; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== ").append(taskName).append(" ===\n");
        if (inputFile != null) sb.append("Файл: ").append(inputFile).append("\n");
        for (String l : lines) sb.append(l).append("\n");
        for (Map.Entry<String, Integer> e : statistics.entrySet()) {
            sb.append(e.getKey()).append(" : ").append(e.getValue()).append("\n");
        }
        return sb.toString();
    }
}