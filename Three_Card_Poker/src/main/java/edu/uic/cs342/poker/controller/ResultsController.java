package edu.uic.cs342.poker.controller;

import edu.uic.cs342.poker.service.GameService;
import javafx.animation.ScaleTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.util.Duration;

public class ResultsController {
    @FXML
    public Label roundLabel;
    @FXML
    public Label p1WinningsLabel;
    @FXML
    public Label p1totalWinnings;
    @FXML
    public Label p2WinningsLabel;
    @FXML
    public Button playNextRound;
    @FXML
    public Label p2totalWinnings;
    @FXML
    public Label dealerStatusLabel;
    @FXML
    public Label p2ResultLabel;
    @FXML
    public Label p1ResultLabel;

    private GameService gameService;
    private Runnable nextRound;

    public void setGameService(GameService gameService){
        this.gameService=gameService;

        roundLabel.setText("Round #" + gameService.getCurrentRound());

        if(gameService.dealerQualifies()){
            dealerStatusLabel.setText("Dealer Qualified");
        }else{
            dealerStatusLabel.setText("Dealer is not Qualified");
        }

        p1WinningsLabel.setText("Player 1 Round Winnings: $"+gameService.getPlayer1RoundWinnings());
        p1totalWinnings.setText("Player 1 Total Winnings: $"+gameService.getPlayer1().getTotalWinnings());
        p2WinningsLabel.setText("Player 2 Round Winnings: $"+gameService.getPlayer2RoundWinnings());
        p2totalWinnings.setText("Player 2 Total Winnings: $"+gameService.getPlayer2().getTotalWinnings());

        p1ResultLabel.setText(gameService.getPlayer1Result());
        p2ResultLabel.setText(gameService.getPlayer2Result());
        startWinningAnimation();
    }
    public void startWinningAnimation(){
        ScaleTransition p1Scale=new ScaleTransition(Duration.millis(600),p1WinningsLabel);
        p1Scale.setFromX(0.8);
        p1Scale.setFromY(0.8);

        p1Scale.setToX(1);
        p1Scale.setToY(1);

        p1Scale.play();

        ScaleTransition p2Scale =new ScaleTransition(Duration.millis(600),p2WinningsLabel);
        p2Scale.setFromX(0.8);
        p2Scale.setFromY(0.8);

        p2Scale.setToX(1);
        p2Scale.setToY(1);

        p2Scale.play();


    }
    public void setNextRound(Runnable nextRound){
        this.nextRound=nextRound;
    }
    @FXML
    public void handleNextRoundButton(ActionEvent actionEvent) {
        if(nextRound!=null){
            nextRound.run();
        }
    }
}
