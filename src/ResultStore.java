
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class ResultStore {

    public static boolean appendResult(String path, String name, int score, String outcome) {

        String result = name + "|" + score + "|" + outcome + System.lineSeparator();

        try {
            Files.write(
                    Paths.get(path),
                    result.getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );

            return true;

        } catch (IOException e) {
            return false;
        }
    }

    public static String[][] loadRecords(String path) {

        return new String[0][0];
    }

    public static int highestWinningScore(String[][] records) {

        return -1;
    }
}
