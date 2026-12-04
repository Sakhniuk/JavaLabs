import java.io.*;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n МЕНЮ ");
            System.out.println("1. Рядок з максимальною кількістю слів");
            System.out.println("2. Шифрування / дешифрування");
            System.out.println("3. Частота тегів на сторінці URL");
            System.out.println("4. Прочитати збережений результат (десеріалізація)");
            System.out.println("0. Вихід");
            System.out.print("Ваш вибір: ");

            try {
                int choice = Integer.parseInt(sc.nextLine().trim());
                switch (choice) {
                    case 1: runTask1(); break;
                    case 2: runTask3(); break;
                    case 3: runTask4(); break;
                    case 4: loadSaved(); break;
                    case 0: return;
                    default: System.out.println("Невірний пункт.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Помилка: введіть число.");
            } catch (Exception e) {
                System.out.println("Помилка виконання: " + e.getMessage());
            }
        }
    }

    private static void runTask1() {
        try {
            System.out.print("Шлях до вхідного текстового файлу: ");
            String in = sc.nextLine().trim();
            ResultData data = Task1.findLineWithMaxWords(in);

            System.out.print("Шлях для збереження результату: ");
            String out = sc.nextLine().trim();
            FileManager.saveObject(data, out);

            System.out.println(data);
        } catch (FileNotFoundException e) {
            System.out.println("Файл не знайдено: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Помилка вводу/виводу: " + e.getMessage());
        }
    }

    private static void runTask3() {
        try {
            System.out.print("Текст для шифрування: ");
            String text = sc.nextLine();
            System.out.print("Шлях до зашифрованого файлу: ");
            String encFile = sc.nextLine().trim();
            System.out.print("Ключовий символ (1 символ): ");
            String k = sc.nextLine();
            if (k.length() != 1) throw new IllegalArgumentException("Ключ має бути 1 символ.");
            char key = k.charAt(0);

            ResultData data = Task3.run(text, encFile, key);

            System.out.print("Шлях для збереження результату: ");
            String out = sc.nextLine().trim();
            FileManager.saveObject(data, out);

            System.out.println(data);
        } catch (IllegalArgumentException e) {
            System.out.println("Некоректне введення: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Помилка вводу/виводу: " + e.getMessage());
        }
    }

    private static void runTask4() {
        try {
            System.out.print("URL сторінки: ");
            String url = sc.nextLine().trim();
            ResultData data = Task4.countTags(url);

            System.out.print("Шлях для збереження результату: ");
            String out = sc.nextLine().trim();
            FileManager.saveObject(data, out);

            System.out.println(data);
        } catch (IOException e) {
            System.out.println("Помилка читання URL: " + e.getMessage());
        }
    }

    private static void loadSaved() {
        try {
            System.out.print("Шлях до збереженого файлу результату: ");
            String path = sc.nextLine().trim();
            ResultData data = FileManager.loadObject(path);
            System.out.println(data);
        } catch (FileNotFoundException e) {
            System.out.println("Файл не знайдено.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Помилка читання об'єкта: " + e.getMessage());
        }
    }
}