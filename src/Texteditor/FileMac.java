package Texteditor;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

public class FileMac {
    public static void main(String[] args) {
        Path p = Paths.get(System.getProperty("user.home"), "Desktop", "textDatei.txt");
        try {
            if (Files.notExists(p)) {
                Files.createDirectories(p.getParent());
                Files.createFile(p);
            }
            String s = Files.readString(p, StandardCharsets.UTF_8);
            String out = s + "Hi U27!";
            Files.writeString(p, out, StandardCharsets.UTF_8, StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println(Files.readString(p, StandardCharsets.UTF_8));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
