package edu.uic.cs342.poker.model;

import java.util.Stack;
import java.util.Collections;

public class Deck {
    private Stack<Card> deck;

    public Deck(){
        deck =new Stack<>();
        initialize();
    }

    public void initialize(){
        deck.clear();

        String[] cardTypes={"Spade","Heartine","Club","Diamond"};
        for(int i=0;i< cardTypes.length;i++){
            for(int x=0;x<=12;x++){
                Card card=new Card(cardTypes[i],x+2);
                deck.push(card);
            }
        }

    }

    public void shuffleDeck(){
        Collections.shuffle(deck);
    }

    public Card dealCard(){
        if(deck.isEmpty()){
            throw new IllegalArgumentException("Deck Has No Cards Remaining");
        }
        return deck.pop();
    }

    public int cardsRemaining(){
        return deck.size();
    }




}
