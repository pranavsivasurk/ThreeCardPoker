package edu.uic.cs342.poker;

import edu.uic.cs342.poker.model.Card;
import edu.uic.cs342.poker.model.Dealer;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DealerTest {
    @Test
    void testIntializeDealerHand(){
        Dealer dealer=new Dealer();

        int resultNum=dealer.getHand().size();
        assertEquals(0,resultNum);

    }
    @Test
    void testDealHand(){
        ArrayList<Card> hand=new ArrayList<>();

        Dealer dealer=new Dealer();
        hand=dealer.dealHand();


        int resultNum=hand.size();
        assertEquals(3,resultNum);

    }
    @Test
    void testSetDealerHand(){
        ArrayList<Card> hand=new ArrayList<>();

        Dealer dealer=new Dealer();
        hand=dealer.setDealerHand();


        int resultNum=hand.size();
        assertEquals(3,resultNum);

        resultNum=dealer.getHand().size();
        assertEquals(3,resultNum);

    }
    @Test
    void testResetDealer(){
        Dealer dealer=new Dealer();
        dealer.setDealerHand();

        int resultNum=dealer.getHand().size();
        assertEquals(3,resultNum);

        dealer.initDeck();

        resultNum=dealer.getHand().size();
        assertEquals(0,resultNum);
    }

    @Test
    void testDealTwoHands(){
        Dealer dealer=new Dealer();

        ArrayList<Card> dealerHand=new ArrayList<>();
        ArrayList<Card> playerHand=new ArrayList<>();

        dealerHand=dealer.dealHand();
        playerHand=dealer.dealHand();

        int resultNum=dealerHand.size();
        assertEquals(3,resultNum);


        resultNum=playerHand.size();
        assertEquals(3,resultNum);
    }

}
