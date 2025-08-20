package Texteditor;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

public class FileWin {
    public static void main(String[] args) {
        Path p = Paths.get(System.getProperty("user.home"), "AppFX6", "newU27.txt");
        try {
            Files.createDirectories(p.getParent());
            if (Files.notExists(p)) Files.createFile(p);
            String existing = Files.readString(p, StandardCharsets.UTF_8);
            String updated = existing + "Hi U27!";
            Files.writeString(p, updated, StandardCharsets.UTF_8, StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println(Files.readString(p, StandardCharsets.UTF_8));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
