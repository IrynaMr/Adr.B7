package com.example.demo1;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.event.ActionEvent;

import java.io.File;

public class FileChooserController {

    @FXML
    private Button btnOpenFileChooser;

    @FXML
    private ImageView imageView;

    @FXML
    void openFileChooser(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Get image");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image", "*.png"));

        Stage stage = (Stage) btnOpenFileChooser.getScene().getWindow();
        File file = fileChooser.showOpenDialog(stage);

        if (file != null) {
            Image image = new Image(file.toURI().toString());
            imageView.setImage(image);
        }
    }
}
