
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class ResultStore {

    private static final int MAX_RECORDS = 50;
    private static final int MAX_NAME_LENGTH = 20;

    public static boolean appendResult(String path, String name, int score, String outcome) {

        if (path == null || path.trim().isEmpty()) {
            return false;
        }

        if (!isValidName(name) || score < 0 || !isValidOutcome(outcome)) {
            return false;
        }

        String record = name + "|" + score + "|" + outcome + "\n";

        try {
            Path file = Path.of(path);

            if (needsNewline(file)) {
                record = "\n" + record;
            }

            Files.writeString(
                    file,
                    record,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );

            return true;

        } catch (IOException | InvalidPathException e) {
            return false;
        }
    }

    public static String[][] loadRecords(String path) {

        if (path == null || path.trim().isEmpty()) {
            return new String[0][0];
        }

        String[][] found = new String[MAX_RECORDS][];
        int count = 0;

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                        Files.newInputStream(Path.of(path)),
                        StandardCharsets.UTF_8))) {

            String line;

            while ((line = reader.readLine()) != null && count < MAX_RECORDS) {

                String[] fields = line.split("\\|", -1);

                if (isValidRecord(fields)) {
                    found[count] = fields;
                    count++;
                }
            }

        } catch (IOException | InvalidPathException e) {
            return new String[0][0];
        }

        String[][] records = new String[count][3];

        for (int i = 0; i < count; i++) {
            records[i] = found[i];
        }

        return records;
    }

    public static int highestWinningScore(String[][] records) {

        int highest = -1;

        if (records == null) {
            return highest;
        }

        for (int i = 0; i < records.length; i++) {

            if (records[i] != null
                    && records[i].length == 3
                    && "VICTORY".equals(records[i][2])
                    && isValidScore(records[i][1])) {

                int score = Integer.parseInt(records[i][1]);

                if (score > highest) {
                    highest = score;
                }
            }
        }

        return highest;
    }

    public static boolean isValidName(String name) {

        if (name == null || name.isEmpty() || name.length() > MAX_NAME_LENGTH) {
            return false;
        }

        for (int i = 0; i < name.length(); i++) {

            char c = name.charAt(i);

            boolean allowed =
                    (c >= 'a' && c <= 'z')
                            || (c >= 'A' && c <= 'Z')
                            || (c >= '0' && c <= '9')
                            || c == '_'
                            || c == '-';

            if (!allowed) {
                return false;
            }
        }

        return true;
    }

    private static boolean isValidRecord(String[] fields) {

        return fields.length == 3
                && isValidName(fields[0])
                && isValidScore(fields[1])
                && isValidOutcome(fields[2]);
    }

    private static boolean isValidScore(String text) {

        if (text == null || text.isEmpty()) {
            return false;
        }

        for (int i = 0; i < text.length(); i++) {

            if (text.charAt(i) < '0' || text.charAt(i) > '9') {
                return false;
            }
        }

        try {
            Integer.parseInt(text);
            return true;

        } catch (NumberFormatException e) {
            return false;
        }
    }

    private static boolean isValidOutcome(String outcome) {

        return "VICTORY".equals(outcome)
                || "DEFEAT".equals(outcome)
                || "ABANDONED".equals(outcome);
    }

    private static boolean needsNewline(Path file) throws IOException {

        if (!Files.exists(file) || Files.size(file) == 0) {
            return false;
        }

        try (RandomAccessFile reader = new RandomAccessFile(file.toFile(), "r")) {

            reader.seek(reader.length() - 1);

            return reader.read() != '\n';
        }
    }
}
