package com.example.demo1;

import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.Slider;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.paint.Color;
import javafx.event.ActionEvent;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DatePController {

    @FXML
    private Label dateLabel;

    @FXML
    private Label sliderLabel;

    @FXML
    private DatePicker myDatePicker;

    @FXML
    private ColorPicker myColorPicker;

    @FXML
    private Slider mySlider;

    @FXML
    private AnchorPane scenePane;


    @FXML
    void getDate(ActionEvent event) {
        LocalDate myDate = myDatePicker.getValue();
        String dateFormatter = myDate.format(DateTimeFormatter.ofPattern("dd.MM.yyy"));
        dateLabel.setText(dateFormatter);
    }

    @FXML
    void changeColor(ActionEvent event) {
        Color myColor = myColorPicker.getValue();
        scenePane.setBackground(new Background(new BackgroundFill(myColor, null, null)));
    }

    @FXML
    public void initialize() {
        mySlider.valueProperty().addListener(new ChangeListener<Number>() {
            @Override
            public void changed(ObservableValue<? extends Number> observable, Number oldValue, Number newValue) {
                int score = (int) mySlider.getValue();
                sliderLabel.setText(score + " балів");
            }
        });
    }
}
