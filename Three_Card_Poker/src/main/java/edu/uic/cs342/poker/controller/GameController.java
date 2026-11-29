package edu.uic.cs342.poker.controller;

import edu.uic.cs342.poker.service.GameService;
import javafx.animation.FadeTransition;
import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

public class GameController {
    @FXML
    public Label messageLabel;

    @FXML
    public Label roundNumLabel;
    @FXML
    public Label turnNumLabel;
    @FXML
    public Label gameStateLabel;

    @FXML
    public Label dCard1;
    @FXML
    public Label dCard2;
    @FXML
    public Label dCard3;


    @FXML
    public Label player1Status;
    @FXML
    public Label playerCardsText;
    @FXML
    public VBox player1Controls;
    @FXML
    public Label p1card1;
    @FXML
    public Label p1card2;
    @FXML
    public Label p1card3;

    @FXML
    public Button player1BetButton;
    @FXML
    public TextField p1anteField;
    @FXML
    public TextField p1pairPlusField;
    @FXML
    public Button player1PlayButton;
    @FXML
    public Button player1FoldButton;

    @FXML
    public Label player2Status;
    @FXML
    public Label player2CardsText;
    @FXML
    public VBox player2Controls;

    @FXML
    public Label p2card1;
    @FXML
    public Label p2card2;
    @FXML
    public Label p2card3;

    @FXML
    public Button player2BetButton;
    @FXML
    public TextField p2anteField;
    @FXML
    public TextField p2pairPlusField;

    @FXML
    public Button player2PlayButton;
    @FXML
    public Button player2FoldButton;

    @FXML
    public Label p1WagerLabel;
    @FXML
    public Label p1TotalLabel;
    @FXML
    public Label p2WagerLabel;
    @FXML
    public Label p2TotalLabel;
    @FXML
    public HBox dCardsHBOX;
    @FXML
    public HBox p1CardsHBOX;
    @FXML
    public HBox p2CardsHBOX;

    private Runnable showResults;

    private GameService gameService=new GameService();

    public void setShowResults(Runnable showResults) {
        this.showResults = showResults;
    }

    @FXML
    public void handlePlayer1BetButton(ActionEvent actionEvent) {
        try{
            int anteAmount=Integer.parseInt(p1anteField.getText());
            int pairPlusAmount=0;

            if(!p1pairPlusField.getText().isEmpty()){
                pairPlusAmount=Integer.parseInt(p1pairPlusField.getText());
            }

            gameService.setWagers(anteAmount,pairPlusAmount);
            int totalWagers=anteAmount+pairPlusAmount;
            p1WagerLabel.setText("Current Wagers: $"+totalWagers);
            p1TotalLabel.setText("Total Winnings: $"+ gameService.getPlayer1().getTotalWinnings());
            player1Controls.setDisable(true);
            player2Controls.setDisable(false);

            player1Status.setText("Player 1 - Waiting for Player 2");
            player2Status.setText("Player 2- Your Turn");
            turnNumLabel.setText("Player 2's Turn");

            messageLabel.setText("Player 1 has placed their bets");

        }catch(IllegalArgumentException e){
            messageLabel.setText("Invalid Bet Amount: Enter a values from 5 to 25");
        }
    }

    @FXML
    public void handlePlayer1PlayButton(ActionEvent actionEvent) {
            gameService.play();


            int totalWagers=gameService.getPlayer1().getAnteAmount()+gameService.getPlayer1().getPairPlusAmount()+gameService.getPlayer1().getPlayAmount();
            p1WagerLabel.setText("Current Wagers: $"+totalWagers);


            p1card1.setText("?");
            p1card2.setText("?");
            p1card3.setText("?");

            p2card1.setText(gameService.getPlayer2().getPlayerHand().get(0).getValue()+" "+gameService.getPlayer2().getPlayerHand().get(0).getCardType());
            p2card2.setText(gameService.getPlayer2().getPlayerHand().get(1).getValue()+" "+gameService.getPlayer2().getPlayerHand().get(1).getCardType());
            p2card3.setText(gameService.getPlayer2().getPlayerHand().get(2).getValue()+" "+gameService.getPlayer2().getPlayerHand().get(2).getCardType());
            player2FoldButton.setDisable(false);
            player2PlayButton.setDisable(false);
            player1Controls.setDisable(true);
            player2Controls.setDisable(false);
            player1Status.setText("Player 1 - Has Played");
            player2Status.setText("Player 2 - Your Turn");
            turnNumLabel.setText("Player 2's Turn");

            messageLabel.setText("Player 1 has chosen to play");

    }

    @FXML
    public void handlePlayer1FoldButton(ActionEvent actionEvent) {
        gameService.fold();
        p1card1.setText("?");
        p1card2.setText("?");
        p1card3.setText("?");

        p2card1.setText(gameService.getPlayer2().getPlayerHand().get(0).getValue()+" "+gameService.getPlayer2().getPlayerHand().get(0).getCardType());
        p2card2.setText(gameService.getPlayer2().getPlayerHand().get(1).getValue()+" "+gameService.getPlayer2().getPlayerHand().get(1).getCardType());
        p2card3.setText(gameService.getPlayer2().getPlayerHand().get(2).getValue()+" "+gameService.getPlayer2().getPlayerHand().get(2).getCardType());
        player1Controls.setDisable(true);
        player2Controls.setDisable(false);

        player2PlayButton.setDisable(false);
        player2FoldButton.setDisable(false);

        player1Status.setText("Player 1- Has Folded");
        player2Status.setText("Player 2- Your Turn");
        turnNumLabel.setText("Player 2's Turn");

        messageLabel.setText("Player 1 has Chosen to Fold");
    }

    @FXML
    public void handlePlayer2BetButton(ActionEvent actionEvent) {
        try{
            int anteAmount=Integer.parseInt(p2anteField.getText());
            int pairPlusAmount=0;

            if(!p2pairPlusField.getText().isEmpty()){
                pairPlusAmount=Integer.parseInt(p2pairPlusField.getText());
            }

            gameService.setWagers(anteAmount,pairPlusAmount);
            int totalWagers=anteAmount+pairPlusAmount;
            p2WagerLabel.setText("Current Wagers: $"+totalWagers);
            p2TotalLabel.setText("Total Winnings: $"+ gameService.getPlayer2().getTotalWinnings());

            p1card1.setText(gameService.getPlayer1().getPlayerHand().get(0).getValue()+" "+gameService.getPlayer1().getPlayerHand().get(0).getCardType());
            p1card2.setText(gameService.getPlayer1().getPlayerHand().get(1).getValue()+" "+gameService.getPlayer1().getPlayerHand().get(1).getCardType());
            p1card3.setText(gameService.getPlayer1().getPlayerHand().get(2).getValue()+" "+gameService.getPlayer1().getPlayerHand().get(2).getCardType());

            FadeTransition fadeTransition=new FadeTransition(Duration.millis(600),p1CardsHBOX);
            fadeTransition.setFromValue(0);
            fadeTransition.setToValue(1);
            fadeTransition.play();

            player1BetButton.setDisable(true);
            player2BetButton.setDisable(true);
            player1PlayButton.setDisable(false);
            player1FoldButton.setDisable(false);

            p1anteField.setDisable(true);
            p1pairPlusField.setDisable(true);

            p2anteField.setDisable(true);
            p2pairPlusField.setDisable(true);
            
            player2Controls.setDisable(true);
            player1Controls.setDisable(false);
            gameStateLabel.setText("Decision");

            player2Status.setText("Player 2 - Waiting for Player 1");
            player1Status.setText("Player 1 - Your Turn");
            turnNumLabel.setText("Player 1's Turn");

            messageLabel.setText("Player 2 has placed their bets");

        }catch(IllegalArgumentException e){
            messageLabel.setText("Invalid Bet Amount: Enter a values from 5 to 25");
        }
    }

    @FXML
    public void handlePlayer2PlayButton(ActionEvent actionEvent) {
        gameService.play();

        int totalWagers=gameService.getPlayer2().getAnteAmount()+gameService.getPlayer2().getPairPlusAmount()+gameService.getPlayer2().getPlayAmount();
        p2WagerLabel.setText("Current Wagers: $"+totalWagers);

        dCard1.setText(gameService.getDealer().getHand().get(0).getValue()+" "+gameService.getDealer().getHand().get(0).getCardType());
        dCard2.setText(gameService.getDealer().getHand().get(1).getValue()+" "+gameService.getDealer().getHand().get(1).getCardType());
        dCard3.setText(gameService.getDealer().getHand().get(2).getValue()+" "+gameService.getDealer().getHand().get(2).getCardType());

        p1card1.setText(gameService.getPlayer1().getPlayerHand().get(0).getValue()+" "+gameService.getPlayer1().getPlayerHand().get(0).getCardType());
        p1card2.setText(gameService.getPlayer1().getPlayerHand().get(1).getValue()+" "+gameService.getPlayer1().getPlayerHand().get(1).getCardType());
        p1card3.setText(gameService.getPlayer1().getPlayerHand().get(2).getValue()+" "+gameService.getPlayer1().getPlayerHand().get(2).getCardType());


        player2Controls.setDisable(true);
        player1Controls.setDisable(true);
        player2Status.setText("Player 2 - Has Played");

        turnNumLabel.setText("Round Finished");
        gameStateLabel.setText("Results");

        messageLabel.setText("Both Players have finished making their decisions");
        animateDealerCards();
    }

    @FXML
    public void handlePlayer2FoldButton(ActionEvent actionEvent) {
        gameService.fold();

        dCard1.setText(gameService.getDealer().getHand().get(0).getValue()+" "+gameService.getDealer().getHand().get(0).getCardType());
        dCard2.setText(gameService.getDealer().getHand().get(1).getValue()+" "+gameService.getDealer().getHand().get(1).getCardType());
        dCard3.setText(gameService.getDealer().getHand().get(2).getValue()+" "+gameService.getDealer().getHand().get(2).getCardType());

        p1card1.setText(gameService.getPlayer1().getPlayerHand().get(0).getValue()+" "+gameService.getPlayer1().getPlayerHand().get(0).getCardType());
        p1card2.setText(gameService.getPlayer1().getPlayerHand().get(1).getValue()+" "+gameService.getPlayer1().getPlayerHand().get(1).getCardType());
        p1card3.setText(gameService.getPlayer1().getPlayerHand().get(2).getValue()+" "+gameService.getPlayer1().getPlayerHand().get(2).getCardType());

        player1Controls.setDisable(true);
        player2Controls.setDisable(true);


        player2Status.setText("Player 2- Has Folded");
        turnNumLabel.setText("Round Finished");
        gameStateLabel.setText("Results");
        messageLabel.setText("Both Players have finished making their decisions");

        animateDealerCards();
    }

    private void animateDealerCards(){
        TranslateTransition translateTransition= new TranslateTransition(Duration.millis(1000), dCardsHBOX);
        translateTransition.setFromY(-30);
        translateTransition.setToY(0);

        translateTransition.setOnFinished(event-> {
            if(showResults!=null){
                showResults.run();
            }
        });
        translateTransition.play();
    }
    public GameService getGameService() {
        return gameService;
    }

    public void setGameService(GameService gameService) {

        this.gameService = gameService;
        roundNumLabel.setText("Round #"+gameService.getCurrentRound());

        p1TotalLabel.setText("Total Winnings: $"+gameService.getPlayer1().getTotalWinnings());
        p2TotalLabel.setText("Total Winnings: $"+gameService.getPlayer2().getTotalWinnings());

        if(gameService.getPlayer1AnteAmount()>0){
            p1anteField.setText(gameService.getPlayer1AnteAmount()+"");
            p1anteField.setDisable(true);
            p1WagerLabel.setText("Carried Ante: $"+gameService.getPlayer1AnteAmount());
        }
        if(gameService.getPlayer2AnteAmount()>0){
            p2anteField.setText(gameService.getPlayer2AnteAmount()+"");
            p2anteField.setDisable(true);
            p2WagerLabel.setText("Carried Ante: $"+gameService.getPlayer2AnteAmount());
        }

    }
}
