package com.example.demo1;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.Slider;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class AudioPlayerController implements Initializable {

    @FXML
    private Slider volumeSlider;

    @FXML
    private ProgressBar audioProgress;

    @FXML
    private Label label_audio;

    private File file;
    private File[] files;
    private Media media;
    private MediaPlayer mediaPlayer;

    private ArrayList<File> songs;
    private int songNumber = 0;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        file = new File("src/main/resources/music");
        files = file.listFiles();

        songs = new ArrayList<>();
        if (files != null) {
            for (File f : files) {
                songs.add(f);
                System.out.println(f);
            }
        }

        if (!songs.isEmpty()) {
            media = new Media(songs.get(songNumber).toURI().toString());
            mediaPlayer = new MediaPlayer(media);
        }

        volumeSlider.valueProperty().addListener(new ChangeListener<Number>() {
            @Override
            public void changed(ObservableValue<? extends Number> observableValue, Number number, Number t1) {
                if (mediaPlayer != null) {
                    mediaPlayer.setVolume(volumeSlider.getValue() * 0.01);
                }
            }
        });
    }

    @FXML
    void play(ActionEvent event) {
        if (mediaPlayer != null) {
            mediaPlayer.play();
            label_audio.setText(songs.get(songNumber).getName());
        }
    }

    @FXML
    void pause(ActionEvent event) {
        if (mediaPlayer != null) {
            mediaPlayer.pause();
            label_audio.setText(songs.get(songNumber).getName());
        }
    }

    @FXML
    void next(ActionEvent event) {
        if (songs.isEmpty()) return;

        if (songNumber < songs.size() - 1) {
            songNumber++;
        } else {
            songNumber = 0;
        }

        mediaPlayer.stop();
        media = new Media(songs.get(songNumber).toURI().toString());
        mediaPlayer = new MediaPlayer(media);

        label_audio.setText(songs.get(songNumber).getName());
        mediaPlayer.play();
    }

    @FXML
    void previous(ActionEvent event) {
        if (songs.isEmpty()) return;

        if (songNumber > 0) {
            songNumber--;
        } else {
            songNumber = songs.size() - 1;
        }

        mediaPlayer.stop();
        media = new Media(songs.get(songNumber).toURI().toString());
        mediaPlayer = new MediaPlayer(media);

        label_audio.setText(songs.get(songNumber).getName());
        mediaPlayer.play();
    }
}
