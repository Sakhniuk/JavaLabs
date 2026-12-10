import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

public class DirectoryWordCounter {

    public static void main(String[] args) {
        if (args.length != 3) {
            System.err.println("Usage: java DirectoryWordCounter <directory> <letter> <output_file>");
            System.exit(1);
        }

        String dirPath = args[0];
        if (args[1].isEmpty()) {
            System.err.println("Error: letter cannot be empty.");
            return;
        }

        char letter = Character.toLowerCase(args[1].charAt(0));
        String outputFile = args[2];

        File dir = new File(dirPath);
        if (!dir.isDirectory()) {
            System.err.println("Error: " + dirPath + " is not a directory.");
            return;
        }

        long start = System.nanoTime();
        ForkJoinPool pool = new ForkJoinPool();
        DirectoryTask task = new DirectoryTask(dir, letter);
        List<String> results = pool.invoke(task);
        long end = System.nanoTime();

        try {
            Files.write(Paths.get(outputFile), results, StandardCharsets.UTF_8);

            System.out.println(" Вміст файлу " + outputFile + " :");
            for (String line : results) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }

        System.out.printf("Total time: %.2f ms%n", (end - start) / 1_000_000.0);
    }

    static class DirectoryTask extends RecursiveTask<List<String>> {
        private final File directory;
        private final char letter;

        DirectoryTask(File directory, char letter) {
            this.directory = directory;
            this.letter = letter;
        }

        @Override
        protected List<String> compute() {
            List<String> results = new ArrayList<>();
            File[] files = directory.listFiles();
            if (files == null) return results;

            List<DirectoryTask> subTasks = new ArrayList<>();

            for (File file : files) {
                if (file.isDirectory()) {
                    DirectoryTask subTask = new DirectoryTask(file, letter);
                    subTask.fork();
                    subTasks.add(subTask);
                } else if (file.isFile() && file.getName().toLowerCase().endsWith(".txt")) {
                    int count = countWordsStartingWith(file, letter);
                    if (count > 0) {
                        results.add(file.getAbsolutePath() + ": " + count);
                    }
                }
            }

            for (DirectoryTask subTask : subTasks) {
                results.addAll(subTask.join());
            }

            return results;
        }

        private int countWordsStartingWith(File file, char letter) {
            int count = 0;
            try {
                List<String> lines = Files.readAllLines(file.toPath(), StandardCharsets.UTF_8);
                for (String line : lines) {
                    String[] words = line.split("\\s+");
                    for (String word : words) {
                        String clean = word.replaceAll("[^a-zA-Zа-яА-ЯіІїЇєЄґҐ]", "");
                        if (!clean.isEmpty() && Character.toLowerCase(clean.charAt(0)) == letter) {
                            count++;
                        }
                    }
                }
            } catch (IOException e) {
                System.err.println("Cannot read " + file + ": " + e.getMessage());
            }
            return count;
        }
    }
}
