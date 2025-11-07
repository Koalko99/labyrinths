package academy.maze.utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class File {

    public static void writeFile(String filePath, String content) {
        try {
            Path path = Path.of(filePath);
            Files.writeString(path, content);
        } catch (IOException e) {
            System.out.println("Error to write content to file " + filePath);
        }
    }

    public static String readFile(String filePath) {
        try {
            Path path = Path.of(filePath);
            return Files.readString(path);
        } catch (IOException e) {
            System.out.println("Error of read content from file " + filePath);
            return "";
        }
    }
}
