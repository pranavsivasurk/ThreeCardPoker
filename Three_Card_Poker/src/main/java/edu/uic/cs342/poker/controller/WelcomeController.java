package edu.uic.cs342.poker.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;

public class WelcomeController {
    @FXML
    private Label welcomeLabel;

    private Runnable startGame;
    private Runnable exitGame;
    private Runnable showRules;
    private Runnable switchTheme;

    @FXML
    private void handleStartButton() {
        if(startGame!=null){
            startGame.run();
        }
    }
    @FXML
    public void handleRulesButton(ActionEvent actionEvent) {
        if(showRules!=null){
            showRules.run();
        }
    }

    @FXML
    public void handleExitButton(ActionEvent actionEvent) {
        if(exitGame!=null){
            exitGame.run();
        }
    }
    @FXML
    public void handleSwitchThemeButton(ActionEvent actionEvent) {
        if(switchTheme!=null){
            switchTheme.run();
        }
    }

    public void setStartGame(Runnable startGame){
        this.startGame=startGame;
    }
    public void setShowRules(Runnable showRules){
        this.showRules=showRules;
    }
    public void setSwitchTheme(Runnable switchTheme) {
        this.switchTheme = switchTheme;
    }
    public void setExitGame(Runnable exitGame){
        this.exitGame=exitGame;
    }


}
