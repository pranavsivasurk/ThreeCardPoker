package edu.uic.cs342.poker.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class RulesController {
    private Runnable goBack;

    public void setGoBack(Runnable goBack){
        this.goBack=goBack;
    }
    @FXML
    public void handleBackButton(ActionEvent actionEvent){
        if(goBack!=null){
            goBack.run();
        }
    }
}
