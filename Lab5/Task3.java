import java.io.*;

public class Task3 {

    static class ShiftFilterWriter extends FilterWriter {
        private final int keyShift;
        public ShiftFilterWriter(Writer out, int keyShift) {
            super(out);
            this.keyShift = keyShift;
        }
        @Override
        public void write(int c) throws IOException {
            super.write(c + keyShift);
        }
        @Override
        public void write(char[] cbuf, int off, int len) throws IOException {
            for (int i = off; i < off + len; i++) write(cbuf[i]);
        }
        @Override
        public void write(String str, int off, int len) throws IOException {
            for (int i = off; i < off + len; i++) write(str.charAt(i));
        }
    }

    static class ShiftFilterReader extends FilterReader {
        private final int keyShift;
        public ShiftFilterReader(Reader in, int keyShift) {
            super(in);
            this.keyShift = keyShift;
        }
        @Override
        public int read() throws IOException {
            int c = super.read();
            return c == -1 ? -1 : c - keyShift;
        }
        @Override
        public int read(char[] cbuf, int off, int len) throws IOException {
            int n = super.read(cbuf, off, len);
            if (n == -1) return -1;
            for (int i = off; i < off + n; i++) cbuf[i] = (char)(cbuf[i] - keyShift);
            return n;
        }
    }

    public static void encrypt(String inputText, String outputFile, char keyChar) throws IOException {
        int shift = keyChar;
        try (FilterWriter fw = new ShiftFilterWriter(
                new BufferedWriter(new FileWriter(outputFile)), shift)) {
            fw.write(inputText);
        }
    }

    public static String decrypt(String inputFile, char keyChar) throws IOException {
        int shift = keyChar;
        StringBuilder sb = new StringBuilder();
        try (FilterReader fr = new ShiftFilterReader(
                new BufferedReader(new FileReader(inputFile)), shift)) {
            int c;
            while ((c = fr.read()) != -1) sb.append((char) c);
        }
        return sb.toString();
    }

    public static ResultData run(String inputText, String encryptedFile,
                                 char keyChar) throws IOException {
        ResultData result = new ResultData("Завдання 3: шифрування/дешифрування");
        result.setInputFile(encryptedFile);

        encrypt(inputText, encryptedFile, keyChar);
        String decrypted = decrypt(encryptedFile, keyChar);

        result.getLines().add("Ключовий символ: '" + keyChar + "' (код " + (int)keyChar + ")");
        result.getLines().add("Оригінал:   " + inputText);
        result.getLines().add("Розшифровано: " + decrypted);
        result.getLines().add("Співпадіння: " + inputText.equals(decrypted));
        return result;
    }
}