package com.example.demo1;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class EditController {
    @FXML
    private TextField txtPIP;

    @FXML
    private TextField txtPHONE;

    private Person person;
    public Person getPerson(){
        return person;
    }
    public void setPerson(Person person){
      this.person = person;
      txtPIP.setText(person.getPIP());
      txtPHONE.setText(person.getPHONE());
    }


    @FXML
    void actionSave(ActionEvent event) {
        person.setPIP(txtPIP.getText());
        person.setPHONE(txtPHONE.getText());
        actionClose(event);
    }
    @FXML
    void actionClose(ActionEvent event) {
        Node source = (Node) event.getSource();
        Stage stage = (Stage) source.getScene().getWindow();
        stage.hide();
    }

    public void setNewStage(Stage newStage) {

    }
}
