package core.basesyntax;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class FileWork {
    public String[] readFromFile(String fileName) {
        try {
            String content = Files.readString(Path.of(fileName));

            return Arrays.stream(content.toLowerCase().split("[\\s\\p{Punct}]+"))
                    .filter(word -> word.startsWith("w"))
                    .sorted()
                    .toArray(String[]::new);

        } catch (IOException e) {
            return new String[0];
        }
    }
}
