package io.jfxdevelop.lab5_hard;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.Node;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class HelloController {

    @FXML
    private TextArea notesTextArea;

    @FXML
    protected void saveNotesToFile() {
        // Получаем ссылку на сцену и затем на Stage
        Node source = notesTextArea;
        Stage stage = (Stage) source.getScene().getWindow();

        // Создаем FileChooser
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Сохранить заметку");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Текстовые файлы (*.txt)", "*.txt"));
        fileChooser.setInitialFileName("заметка.txt");

        // Показываем диалог сохранения
        java.io.File selectedFile = fileChooser.showSaveDialog(stage);

        if (selectedFile != null) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(selectedFile))) {
                writer.write(notesTextArea.getText());
                showSuccessAlert("Заметка успешно сохранена!");
            } catch (IOException e) {
                showErrorAlert("Ошибка при сохранении файла: " + e.getMessage());
            }
        }
    }


    private void showSuccessAlert(String message) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Успех");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showErrorAlert(String message) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Ошибка");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}