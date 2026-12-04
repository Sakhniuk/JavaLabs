import java.io.*;
import java.net.*;
import java.util.*;
import java.util.regex.*;

public class Task4 {

    public static ResultData countTags(String urlStr) throws IOException {
        ResultData result = new ResultData("Завдання 4: частота HTML-тегів");
        result.setInputFile(urlStr);

        StringBuilder html = new StringBuilder();
        HttpURLConnection conn = (HttpURLConnection) new URL(urlStr).openConnection();
        conn.setConnectTimeout(5000);
        conn.setReadTimeout(5000);
        conn.setRequestProperty("User-Agent", "Mozilla/5.0");
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(conn.getInputStream(), "UTF-8"))) {
            String line;
            while ((line = br.readLine()) != null) html.append(line).append('\n');
        }

        Map<String, Integer> freq = new TreeMap<>();
        Matcher m = Pattern.compile("<\\s*([a-zA-Z][a-zA-Z0-9]*)[^>]*>")
                .matcher(html);
        while (m.find()) {
            String tag = m.group(1).toLowerCase();
            freq.merge(tag, 1, Integer::sum);
        }

        result.getLines().add(" За лексикографічним порядком ");
        for (Map.Entry<String, Integer> e : freq.entrySet()) {
            result.getLines().add(e.getKey() + " = " + e.getValue());
        }

        List<Map.Entry<String, Integer>> list = new ArrayList<>(freq.entrySet());
        list.sort(Map.Entry.<String, Integer>comparingByValue()
                .thenComparing(Map.Entry.comparingByKey()));

        result.getLines().add(" За зростанням частоти ");
        for (Map.Entry<String, Integer> e : list) {
            result.getLines().add(e.getKey() + " = " + e.getValue());
        }
        return result;
    }
}
