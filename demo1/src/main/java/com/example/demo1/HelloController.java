package com.example.demo1;

import javafx.collections.ListChangeListener;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URISyntaxException;

public class HelloController {

    @FXML
    private Label welcomeText;
    @FXML
    private Button btnAdd;
    @FXML
    private Button btnDelete;
    @FXML
    private Button btnEdit;
    @FXML
    private Button btnSearch;
    @FXML
    private TextField txtSearch;
    @FXML
    private Label labelCount;
    @FXML
    private Button btnDateP;
    @FXML
    private Button btnOpenFileChooser;



    private Stage editDialogStage;
    private EditController editController;

    @FXML
    private TableView<Person> tableAddressBook;
    @FXML
    private TableColumn<Person, String> columnPIP;
    @FXML
    private TableColumn<Person, String> columnPHONE;
    @FXML private Button btnTest;
    @FXML
    private Button btnAudioPlayer;
    @FXML
    private Button btnVideoPlayer;

    private CollectionAddressBook addressBookImpl = new CollectionAddressBook();

    @FXML
    public void initialize() {
        columnPIP.setCellValueFactory(new PropertyValueFactory<>("PIP"));
        columnPHONE.setCellValueFactory(new PropertyValueFactory<>("PHONE"));

        addressBookImpl.getPersonList().addListener(new ListChangeListener<Person>() {
            @Override
            public void onChanged(Change<? extends Person> change) {
                updateCountLabel();
            }
        });

        addressBookImpl.fillTestData();
        tableAddressBook.setItems(addressBookImpl.getPersonList());
        updateCountLabel();
    }

    private void updateCountLabel() {
        labelCount.setText("Кількість записів: " + addressBookImpl.getPersonList().size());
    }

    @FXML
    void openNewWindow(ActionEvent event) throws IOException, URISyntaxException {
        Button clickedButton = (Button) event.getSource();

        switch (clickedButton.getId()) {
            case "btnAdd":
                showEditWindow(null);
                break;
            case "btnEdit":
                Person selected = tableAddressBook.getSelectionModel().getSelectedItem();
                if (selected != null) {
                    showEditWindow(selected);
                    tableAddressBook.refresh();
                }
                break;
            case "btnDelete":
                deleteRecord();
                break;
        }
    }

    private void showEditWindow(Person person) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("edit.fxml"));
            Parent fxmlEdit = fxmlLoader.load();
            editController = fxmlLoader.getController();

            if (person != null) {
                editController.setPerson(person);
            } else {
                editController.setPerson(new Person());
            }

            editDialogStage = new Stage();
            editDialogStage.setTitle("Редагування");
            editDialogStage.setScene(new Scene(fxmlEdit, 600, 200));
            editDialogStage.initModality(Modality.WINDOW_MODAL);
            editDialogStage.initOwner(btnAdd.getScene().getWindow());
            editDialogStage.showAndWait();

            if (person == null) {
                addressBookImpl.add(editController.getPerson());
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void deleteRecord() {
        Person selected = tableAddressBook.getSelectionModel().getSelectedItem();
        if (selected != null) {
            addressBookImpl.delete(selected);
            new_Alert(null);
        }
    }


    @FXML
    void new_Alert(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Видалення");
        alert.setHeaderText("Результат:");
        alert.setContentText("Ви успішно видалили запис!");
        DialogPane dialogPane = alert.getDialogPane();
        dialogPane.getStylesheets().add(getClass().getResource("my.css").toExternalForm());
        alert.showAndWait();
    }

    @FXML
    void openNewWindowOtherLabs() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("other.labs.fxml"));
            Parent root = fxmlLoader.load();

            Stage stage = new Stage();
            stage.setTitle("Other Labs");
            stage.setScene(new Scene(root, 600, 400));
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(btnSearch.getScene().getWindow());
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void openTest() {
        Stage stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("sample.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load(), 800, 400);
            stage.setTitle("Test");
            stage.setScene(scene);
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(btnAdd.getScene().getWindow());

            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    void openNewWindowDateP() {
        Stage stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("lab_7.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load(), 600, 300);
            stage.setTitle("DatePicker");
            stage.setScene(scene);
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(btnDateP.getScene().getWindow());


            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void openFileChooserWindow() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("file_chooser.fxml"));
            Stage stage = new Stage();
            stage.setTitle("File Chooser");
            stage.setScene(new Scene(fxmlLoader.load(), 400, 300));
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(btnOpenFileChooser.getScene().getWindow());
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    void openAudioPlayerWindow() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("audioPlayer.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Audio Player");
            stage.setScene(new Scene(loader.load(), 800, 400));
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(btnAudioPlayer.getScene().getWindow());
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    void openVideoPlayerWindow() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("VideoPlayer.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Video Player");
            stage.setScene(new Scene(loader.load(), 800, 600));
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(btnVideoPlayer.getScene().getWindow());
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
