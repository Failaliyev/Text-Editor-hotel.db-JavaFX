module textEditor {
    requires javafx.graphics;
    requires javafx.controls;

    exports Texteditor;
    opens textEditor to javafx.fxml;
}
