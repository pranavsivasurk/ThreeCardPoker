package edu.uic.cs342.poker.model;

public class Card {

    private String cardType;
    private int value;

    public Card(String cardType, int value){
        if(cardType==null){
            throw new IllegalArgumentException("Null Card Type");
        }
        if( !cardType.equals("Spade") && ! cardType.equals("Diamond") && ! cardType.equals("Club") && ! cardType.equals("Heartine")){
            throw new IllegalArgumentException("Invalid Card Type");
        }
        if(value<=1 || value>=15){
            throw new IllegalArgumentException("Invalid Card Value, correct value ranges from 2-14");
        }

        this.cardType=cardType;
        this.value=value;
    }

    public String getCardType() {
        return cardType;
    }



    public int getValue() {
        return value;
    }



}
