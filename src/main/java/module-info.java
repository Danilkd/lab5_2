module io.jfxdevelop.lab5_hard {
    requires javafx.controls;
    requires javafx.fxml;


    opens io.jfxdevelop.lab5_hard to javafx.fxml;
    exports io.jfxdevelop.lab5_hard;
}