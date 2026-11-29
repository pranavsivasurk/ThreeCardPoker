package edu.uic.cs342.poker.service;

import edu.uic.cs342.poker.gamelogic.ThreeCardLogic;
import edu.uic.cs342.poker.model.Card;
import edu.uic.cs342.poker.model.Dealer;
import edu.uic.cs342.poker.model.Player;

import java.util.ArrayList;

public class GameService {

    private int currentRound;
    private int currentTurn;
    private Dealer dealer;
    private Player player1;
    private Player player2;

    private String player1Result;
    private String player2Result;

    private int player1RoundWinnings;
    private int player2RoundWinnings;

    private int player1AnteAmount;
    private int player2AnteAmount;

    private boolean resultsCalculated;

    private String gameState;
    private int numPlayersCompletedTurn;

    private boolean player1HasFolded;
    private boolean player2HasFolded;

    public GameService(){
        dealer=new Dealer();
        player1=new Player();
        player2=new Player();
        currentTurn=1;
        currentRound=1;
        gameState="Take Bets";
        numPlayersCompletedTurn=0;
    }

    public boolean isPlayer2HasFolded() {
        return player2HasFolded;
    }

    public boolean isPlayer1HasFolded() {
        return player1HasFolded;
    }

    public int getPlayer2AnteAmount() {
        return player2AnteAmount;
    }

    public int getPlayer1AnteAmount() {
        return player1AnteAmount;
    }

    public boolean isResultsCalculated() {
        return resultsCalculated;
    }

    public int getNumPlayersCompletedTurn() {
        return numPlayersCompletedTurn;
    }

    public int getPlayer1RoundWinnings() {
        return player1RoundWinnings;
    }

    public int getPlayer2RoundWinnings() {
        return player2RoundWinnings;
    }

    public int getCurrentRound() {
        return currentRound;
    }

    public int getCurrentTurn() {
        return currentTurn;
    }

    public Dealer getDealer() {
        return dealer;
    }

    public Player getPlayer1() {
        return player1;
    }

    public Player getPlayer2() {
        return player2;
    }

    public String getGameState(){
        return gameState;
    }

    public String getPlayer1Result() {
        return player1Result;
    }

    public String getPlayer2Result() {
        return player2Result;
    }

    public void updateTurn(){
        if(currentTurn==1){
            currentTurn=2;
        }else{
            currentTurn=1;
        }
    }

    public Player getCurrentPlayer(){
        if(currentTurn==1){
            return player1;
        }else{
            return player2;
        }
    }

    public void setWagers(int anteAmount,int pairPlusAmount){
        if(!gameState.equals("Take Bets")){
            throw new IllegalArgumentException("Currently Not taking bets state");
        }

        if(anteAmount<5 || anteAmount>25){
            throw new IllegalArgumentException("Enter a valid Amount between 5-25");
        }
        if(pairPlusAmount !=0 &&( pairPlusAmount<5 || pairPlusAmount>25) ){
            throw new IllegalArgumentException("Enter a valid Amount between 5-25");
        }
        if(currentTurn==1 && player1AnteAmount>0){
            if(anteAmount!=player1AnteAmount){
                throw new IllegalArgumentException("Player 1 Must Use the Carried Ante Amount");
            }
        }
        if(currentTurn==2 && player2AnteAmount>0){
            if(anteAmount!=player2AnteAmount){
                throw new IllegalArgumentException("Player 2 Must Use the Carried Ante Amount");
            }
        }

        Player player=getCurrentPlayer();
        player.setAnteAmount(anteAmount);
        player.setPairPlusAmount(pairPlusAmount);


        numPlayersCompletedTurn++;
        updateTurn();

        if(numPlayersCompletedTurn==2){
            gameState="Decision";
            numPlayersCompletedTurn=0;
            dealCards();
        }
    }

    public void dealCards(){
        player1.setPlayerHand(dealer.dealHand());
        player2.setPlayerHand(dealer.dealHand());
        dealer.setDealerHand();

        currentTurn=1;
    }

    public void play(){
        if(!gameState.equals("Decision")){
            throw new IllegalArgumentException("Currently Not in decision state");
        }
        Player player=getCurrentPlayer();
        player.setPlayAmount(player.getAnteAmount());

        numPlayersCompletedTurn++;
        updateTurn();

        if(numPlayersCompletedTurn==2){
            gameState="Results";
            numPlayersCompletedTurn=0;
            calculateResults();
        }
    }

    public void fold(){
        if(!gameState.equals("Decision")){
            throw new IllegalArgumentException("Currently not in Decision state");
        }
        if(currentTurn==1){
            player1HasFolded =true;
        }else{
            player2HasFolded =true;
        }
        numPlayersCompletedTurn++;
        updateTurn();

        if(numPlayersCompletedTurn==2){
            gameState="Results";
            numPlayersCompletedTurn=0;
            calculateResults();
        }
    }

    public boolean dealerQualifies(){
        ArrayList<Card> dealerHand=dealer.getHand();

        int handVal= ThreeCardLogic.evalHand(dealerHand);

        if(handVal>0){
            return true;
        }
        for(int i=0;i<dealerHand.size();i++){
            if(dealerHand.get(i).getValue()>=12){
                return true;
            }
        }
        return false;
    }

    public void calculateResults(){
        if(!gameState.equals("Results")){
            throw new IllegalArgumentException("Currently not in the Results State");
        }
        if(resultsCalculated){
            throw new IllegalArgumentException("Already caluculated the Results");
        }
        player1RoundWinnings=0;
        player2RoundWinnings=0;
        player1AnteAmount=0;
        player2AnteAmount=0;

        if(player1HasFolded){
            int totalAmountLost=player1.getAnteAmount()+ player1.getPairPlusAmount();
            player1RoundWinnings= -totalAmountLost;
            player1Result="Player 1 has Folded";
        }else{
            if(player1.getPairPlusAmount()>0){
                int winnings=ThreeCardLogic.evalPPWinnings(player1.getPlayerHand(),player1.getPairPlusAmount());
                if(winnings==0){
                    player1RoundWinnings-=player1.getPairPlusAmount();
                }else{
                    player1RoundWinnings+=winnings;
                }
            }
            if(dealerQualifies()){
                int resultNum=ThreeCardLogic.compareHands(dealer.getHand(),player1.getPlayerHand());
                if(resultNum==1){
                    player1RoundWinnings+=player1.getAnteAmount()+player1.getPlayAmount();
                    player1Result="Player 1 Won Against The Dealer";
                }else if(resultNum==-1){
                    player1RoundWinnings-=player1.getAnteAmount()+player1.getPlayAmount();
                    player1Result="Player 1 Lost Against The Dealer";
                }else{
                    player1Result="Player 1 Tied with The Dealer";
                }
            }else{
                player1AnteAmount=player1.getAnteAmount();
                player1Result="Dealer Did Not Qualify - Player 1 Ante Carried Forward";
            }
        }
        player1.updateWinnings(player1RoundWinnings);

        if(player2HasFolded){
            int totalAmountLost=player2.getAnteAmount()+ player2.getPairPlusAmount();
            player2RoundWinnings= -totalAmountLost;
            player2Result="Player 2 has Folded";
        }else{
            if(player2.getPairPlusAmount()>0){
                int winnings=ThreeCardLogic.evalPPWinnings(player2.getPlayerHand(),player2.getPairPlusAmount());
                if(winnings==0){
                    player2RoundWinnings-=player2.getPairPlusAmount();

                }else{
                    player2RoundWinnings+=winnings;
                }
            }
            if(dealerQualifies()){
                int resultNum=ThreeCardLogic.compareHands(dealer.getHand(),player2.getPlayerHand());
                if(resultNum==1){
                    player2RoundWinnings+=player2.getAnteAmount()+player2.getPlayAmount();
                    player2Result="Player 2 Won Against The Dealer";
                }else if(resultNum==-1){
                    player2RoundWinnings-=player2.getAnteAmount()+player2.getPlayAmount();
                    player2Result="Player 2 Lost Against The Dealer";
                }else{
                    player2Result="Player 2 Tied with The Dealer";
                }
            }else {
                player2AnteAmount = player2.getAnteAmount();
                player2Result = "Dealer Did Not Qualify - Player 2 Ante Carried Forward";
            }
        }
        player2.updateWinnings(player2RoundWinnings);

        resultsCalculated=true;
    }

    public void startNextRound(){
        if(!gameState.equals("Results")){
            throw new IllegalArgumentException("Current Round not finished yet");
        }
        player1RoundWinnings=0;
        player2RoundWinnings=0;

        player1HasFolded=false;
        player2HasFolded=false;
        resultsCalculated=false;

        player1Result="N/A";
        player2Result="N/A";

        currentRound++;
        currentTurn=1;

        player1.resetRound();
        player2.resetRound();
        dealer.initDeck();

        numPlayersCompletedTurn=0;
        gameState="Take Bets";



    }

}
