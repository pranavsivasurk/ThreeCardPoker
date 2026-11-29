package edu.uic.cs342.poker.model;

import java.util.ArrayList;

public class Dealer {
    private Deck deck;
    private ArrayList<Card> dealerHand;

    public Dealer() {
        deck = new Deck();
        dealerHand = new ArrayList<>();
        deck.shuffleDeck();
    }

    public void initDeck() {
        deck.initialize();
        deck.shuffleDeck();
        dealerHand.clear();
    }

    public ArrayList<Card> getHand() {
        return dealerHand;
    }

    public ArrayList<Card> dealHand() {
        ArrayList<Card> hand = new ArrayList<>();

        hand.add(deck.dealCard());
        hand.add(deck.dealCard());
        hand.add(deck.dealCard());
        return hand;
    }

    public ArrayList<Card> setDealerHand() {
        dealerHand.clear();

        dealerHand.add(deck.dealCard());
        dealerHand.add(deck.dealCard());
        dealerHand.add(deck.dealCard());
        return dealerHand;
    }


}
