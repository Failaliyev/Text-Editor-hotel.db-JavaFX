package Texteditor;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

public class TextEditorWin extends Application {
    private File currentFile;
    private final TextArea area = new TextArea();
    private final Label status = new Label("Status: Ready");

    public static void main(String[] args) { launch(args); }

    @Override
    public void start(Stage stage) {
        MenuItem mOpen = new MenuItem("Open");
        MenuItem mSave = new MenuItem("Save");
        MenuItem mSaveAs = new MenuItem("Save As…");
        MenuItem mExit = new MenuItem("Exit");
        Menu file = new Menu("File", null, mOpen, mSave, mSaveAs, new SeparatorMenuItem(), mExit);

        MenuItem mAbout = new MenuItem("About");
        Menu help = new Menu("Help", null, mAbout);

        MenuBar bar = new MenuBar(file, help);

        FileChooser chooser = new FileChooser();
        chooser.setTitle("Open File");
        chooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Text", "*.txt", "*.text"),
                new FileChooser.ExtensionFilter("All Files", "*.*")
        );

        mOpen.setOnAction(e -> {
            File f = chooser.showOpenDialog(stage);
            if (f != null) {
                currentFile = f;
                try {
                    String txt = Files.readString(f.toPath(), StandardCharsets.UTF_8);
                    area.setText(txt);
                    status.setText("Status: Opened " + f.getName());
                } catch (IOException ex) { error(ex); }
            }
        });

        mSave.setOnAction(e -> {
            if (currentFile == null) {
                File f = chooser.showSaveDialog(stage);
                if (f == null) return;
                currentFile = f;
            }
            try {
                Files.writeString(currentFile.toPath(), area.getText(), StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
                status.setText("Status: Saved " + currentFile.getName());
            } catch (IOException ex) { error(ex); }
        });

        mSaveAs.setOnAction(e -> {
            File f = chooser.showSaveDialog(stage);
            if (f != null) {
                currentFile = f;
                try {
                    Files.writeString(f.toPath(), area.getText(), StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
                    status.setText("Status: Saved " + f.getName());
                } catch (IOException ex) { error(ex); }
            }
        });

        mExit.setOnAction(e -> stage.close());

        mAbout.setOnAction(e -> {
            Alert a = new Alert(Alert.AlertType.INFORMATION, "JFX Text Editor\nVersion 1.0", ButtonType.OK);
            a.setHeaderText(null);
            a.setTitle("About");
            a.showAndWait();
        });

        BorderPane root = new BorderPane();
        root.setTop(bar);
        root.setCenter(area);
        root.setBottom(status);

        Scene scene = new Scene(root, 700, 520);
        stage.setScene(scene);
        stage.setTitle("TextEditor (WIN)");
        stage.show();
    }

    private void error(Exception ex) {
        Alert a = new Alert(Alert.AlertType.ERROR, ex.getMessage(), ButtonType.OK);
        a.setHeaderText("Error");
        a.setTitle("Error");
        a.showAndWait();
    }
}
