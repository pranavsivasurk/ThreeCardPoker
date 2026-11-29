package edu.uic.cs342.poker.model;

import java.util.ArrayList;

public class Player {
    private ArrayList<Card> playerHand;
    private int totalWinnings;
    private int anteAmount;
    private int playAmount;
    private int pairPlusAmount;


    public Player() {
        this.playerHand = new ArrayList<>();
        this.totalWinnings = 0;
        this.anteAmount = 0;
        this.playAmount = 0;
        this.pairPlusAmount = 0;
    }

    public int getPairPlusAmount() {
        return pairPlusAmount;
    }

    public int getPlayAmount() {
        return playAmount;
    }

    public int getTotalWinnings(){
        return totalWinnings;
    }

    public int getAnteAmount() {
        return anteAmount;
    }

    public ArrayList<Card> getPlayerHand(){
        return playerHand;
    }
    public void setPlayerHand(ArrayList<Card> hand){
        playerHand=hand;
    }
    public void setAnteAmount(int newAmount){
        if(newAmount<5 || newAmount>25){
            throw new IllegalArgumentException("Enter a valid Amount between 5-25");
        }
        anteAmount=newAmount;
    }
    public void setPairPlusAmount(int newAmount){

        if(newAmount !=0 &&( newAmount<5 || newAmount>25) ){
            throw new IllegalArgumentException("Enter a valid Amount between 5-25");
        }
        pairPlusAmount=newAmount;
    }

    public void setPlayAmount(int newAmount){
        if(newAmount!=anteAmount){
            throw new IllegalArgumentException("Play Amount has to be equal to the Ante Amount");
        }
        playAmount=newAmount;
    }
    public void updateWinnings(int amount){
        totalWinnings+=amount;
    }

    public void resetRound(){
        playerHand.clear();
        anteAmount=0;
        pairPlusAmount=0;
        playAmount=0;
    }


}
