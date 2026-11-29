package edu.uic.cs342.poker;

import edu.uic.cs342.poker.model.Deck;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DeckTest {
    @Test
    void testInitializeDeck(){
        Deck deck=new Deck();

        int resultNum=deck.cardsRemaining();
        assertEquals(52,resultNum);

    }
    @Test
    void testResetDeck(){
        Deck deck=new Deck();

        for(int i=0;i<10;i++) {
            deck.dealCard();
        }

        int resultNum=deck.cardsRemaining();
        assertEquals(42,resultNum);

        deck.initialize();

        resultNum=deck.cardsRemaining();
        assertEquals(52,resultNum);
    }
    @Test
    void testCardDeal(){
        Deck deck=new Deck();

        deck.dealCard();

        int resultNum=deck.cardsRemaining();
        assertEquals(51,resultNum);

    }
    @Test
    void testShuffleDeck(){
        Deck deck=new Deck();
        int resultNum=deck.cardsRemaining();
        assertEquals(52,resultNum);
        deck.shuffleDeck();
        resultNum=deck.cardsRemaining();
        assertEquals(52,resultNum);

    }
    @Test
    void testEmptyDeckDeal(){
        Deck deck=new Deck();

        for(int i=0;i<52;i++){
            deck.dealCard();
        }

        int resultNum=deck.cardsRemaining();
        assertEquals(0,resultNum);

        assertThrows(IllegalArgumentException.class, ()->{
           deck.dealCard();
        });


    }
}
