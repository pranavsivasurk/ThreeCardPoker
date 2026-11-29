package edu.uic.cs342.poker;

import edu.uic.cs342.poker.gamelogic.ThreeCardLogic;
import edu.uic.cs342.poker.model.Card;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ThreeCardLogicTest {

    @Test
    void testEmptyHand(){
        assertThrows(IllegalArgumentException.class, ()->{
            ThreeCardLogic.evalHand(null);
        });

        ArrayList<Card> hand=new ArrayList<>();
        assertThrows(IllegalArgumentException.class, ()->{
            ThreeCardLogic.evalHand(hand);
        });

    }

    @Test
    void testInvalidCardAmounts(){
        ArrayList<Card> hand=new ArrayList<>();
        hand.add(new Card("Spade", 6));

        assertThrows(IllegalArgumentException.class, ()->{
            ThreeCardLogic.evalHand(hand);
        });
        hand.add(new Card("Heartine", 4));
        hand.add(new Card("Club", 5));
        hand.add(new Card("Spade", 5));

        assertThrows(IllegalArgumentException.class, ()->{
            ThreeCardLogic.evalHand(hand);
        });
    }

    @Test
    void testInvalidCompareHands(){
        ArrayList<Card> hand=new ArrayList<>();

        hand.add(new Card("Heartine", 4));
        hand.add(new Card("Club", 5));
        hand.add(new Card("Spade", 8));


        assertThrows(IllegalArgumentException.class, ()->{
            ThreeCardLogic.compareHands(null, hand);
        });
        assertThrows(IllegalArgumentException.class, ()->{
            ThreeCardLogic.compareHands(hand, null);
        });
    }

    @Test
    void testInvalidPPInputs(){
        ArrayList<Card> hand=new ArrayList<>();

        hand.add(new Card("Club", 5));
        hand.add(new Card("Heartine", 7));

        assertThrows(IllegalArgumentException.class, ()->{
            ThreeCardLogic.evalPPWinnings(hand, 10);
        });
        hand.add(new Card("Spade", 9));

        assertThrows(IllegalArgumentException.class, ()->{
            ThreeCardLogic.evalPPWinnings(hand, -80);
        });

    }
    @Test
    void testAceLowStraight(){
        ArrayList<Card> hand=new ArrayList<>();

        hand.add(new Card("Spade", 2));
        hand.add(new Card("Diamond", 14));
        hand.add(new Card("Club", 3));

        int resultNum=ThreeCardLogic.evalHand(hand);
        assertEquals(3, resultNum);
    }
    @Test
    void testStraight(){
        ArrayList<Card> hand=new ArrayList<>();

        hand.add(new Card("Club", 6));
        hand.add(new Card("Heartine", 7));
        hand.add(new Card("Club", 8));

        int resultNum=ThreeCardLogic.evalHand(hand);
        assertEquals(3, resultNum);

        hand.clear();
        hand.add(new Card("Heartine", 6));
        hand.add(new Card("Heartine", 7));
        hand.add(new Card("Heartine", 8));

        resultNum=ThreeCardLogic.evalHand(hand);
        assertEquals(5, resultNum);


    }
    @Test
    void testFlush(){
        ArrayList<Card> hand=new ArrayList<>();

        hand.add(new Card("Club", 6));
        hand.add(new Card("Club", 8));
        hand.add(new Card("Club", 4));

        int resultNum=ThreeCardLogic.evalHand(hand);
        assertEquals(2, resultNum);

    }
    @Test
    void testPair(){
        ArrayList<Card> hand=new ArrayList<>();

        hand.add(new Card("Diamond", 8));
        hand.add(new Card("Club", 8));
        hand.add(new Card("Spade", 4));

        int resultNum=ThreeCardLogic.evalHand(hand);
        assertEquals(1, resultNum);


    }
    @Test
    void testThreeOfAKind(){
        ArrayList<Card> hand=new ArrayList<>();

        hand.add(new Card("Diamond", 8));
        hand.add(new Card("Spade", 8));
        hand.add(new Card("Heartine", 8));

        int resultNum=ThreeCardLogic.evalHand(hand);
        assertEquals(4, resultNum);
    }
    @Test
    void testHighCard(){
        ArrayList<Card> hand=new ArrayList<>();

        hand.add(new Card("Diamond", 10));
        hand.add(new Card("Spade", 3));
        hand.add(new Card("Heartine", 4));

        int resultNum=ThreeCardLogic.evalHand(hand);
        assertEquals(0, resultNum);
    }

    @Test
    void testStraightWinning(){
        ArrayList<Card> dealerHand=new ArrayList<>();
        ArrayList<Card> playerHand=new ArrayList<>();

        dealerHand.add(new Card("Spade", 10));
        dealerHand.add(new Card("Diamond", 3));
        dealerHand.add(new Card("Club", 4));

        playerHand.add(new Card("Club", 6));
        playerHand.add(new Card("Diamond", 7));
        playerHand.add(new Card("Spade", 8));

        int resultNum=ThreeCardLogic.compareHands(dealerHand,playerHand);
        assertEquals(1, resultNum);

        dealerHand.clear();
        playerHand.clear();

        dealerHand.add(new Card("Diamond", 8));
        dealerHand.add(new Card("Diamond", 9));
        dealerHand.add(new Card("Diamond", 10));

        playerHand.add(new Card("Club", 6));
        playerHand.add(new Card("Diamond", 7));
        playerHand.add(new Card("Heartine", 8));

        resultNum=ThreeCardLogic.compareHands(dealerHand,playerHand);
        assertEquals(-1, resultNum);
    }
    @Test
    void testHigherStraightWinning(){
        ArrayList<Card> dealerHand=new ArrayList<>();
        ArrayList<Card> playerHand=new ArrayList<>();

        dealerHand.add(new Card("Spade", 2));
        dealerHand.add(new Card("Diamond", 3));
        dealerHand.add(new Card("Club", 4));

        playerHand.add(new Card("Club", 6));
        playerHand.add(new Card("Diamond", 7));
        playerHand.add(new Card("Spade", 8));

        int resultNum=ThreeCardLogic.compareHands(dealerHand,playerHand);
        assertEquals(1, resultNum);

    }
    @Test
    void testDealerWinning(){
        ArrayList<Card> dealerHand=new ArrayList<>();
        ArrayList<Card> playerHand=new ArrayList<>();

        dealerHand.add(new Card("Spade", 10));
        dealerHand.add(new Card("Diamond", 10));
        dealerHand.add(new Card("Club", 10));

        playerHand.add(new Card("Club", 8));
        playerHand.add(new Card("Diamond", 8));
        playerHand.add(new Card("Spade", 6));

        int resultNum=ThreeCardLogic.compareHands(dealerHand,playerHand);
        assertEquals(-1,resultNum);
    }
    @Test
    void testPairTie(){
        ArrayList<Card> dealerHand=new ArrayList<>();
        ArrayList<Card> playerHand=new ArrayList<>();

        dealerHand.add(new Card("Spade", 8));
        dealerHand.add(new Card("Diamond", 8));
        dealerHand.add(new Card("Club", 10));

        playerHand.add(new Card("Club", 8));
        playerHand.add(new Card("Heartine", 8));
        playerHand.add(new Card("Spade", 12));

        int resultNum=ThreeCardLogic.compareHands(dealerHand,playerHand);
        assertEquals(1,resultNum);
    }
    @Test
    void testTie(){
        ArrayList<Card> dealerHand=new ArrayList<>();
        ArrayList<Card> playerHand=new ArrayList<>();

        dealerHand.add(new Card("Spade", 9));
        dealerHand.add(new Card("Diamond", 10));
        dealerHand.add(new Card("Club", 11));

        playerHand.add(new Card("Club", 9));
        playerHand.add(new Card("Heartine", 10));
        playerHand.add(new Card("Spade", 11));

        int resultNum=ThreeCardLogic.compareHands(dealerHand,playerHand);
        assertEquals(0,resultNum);

    }

    @Test
    void testStraightEvalWinnings(){

        ArrayList<Card> playerHand=new ArrayList<>();

        playerHand.add(new Card("Diamond", 5));
        playerHand.add(new Card("Diamond", 6));
        playerHand.add(new Card("Diamond", 7));

        int resultNum=ThreeCardLogic.evalPPWinnings(playerHand,10);
        assertEquals( 400,resultNum);

        playerHand.clear();

        playerHand.add(new Card("Spade", 5));
        playerHand.add(new Card("Diamond", 6));
        playerHand.add(new Card("Club", 7));

        resultNum=ThreeCardLogic.evalPPWinnings(playerHand,10);
        assertEquals( 60,resultNum);

    }

    @Test
    void testThreeOfAKindWinnings(){
        ArrayList<Card> playerHand=new ArrayList<>();

        playerHand.add(new Card("Spade", 6));
        playerHand.add(new Card("Diamond", 6));
        playerHand.add(new Card("Club", 6));

        int resultNum=ThreeCardLogic.evalPPWinnings(playerHand,10);
        assertEquals(300,resultNum);

    }

    @Test
    void testFlushWinnings(){
        ArrayList<Card> playerHand=new ArrayList<>();

        playerHand.add(new Card("Club", 4));
        playerHand.add(new Card("Club", 8));
        playerHand.add(new Card("Club", 12));

        int resultNum=ThreeCardLogic.evalPPWinnings(playerHand,10);
        assertEquals(30,resultNum);

    }

    @Test
    void testPairWinnings(){
        ArrayList<Card> playerHand=new ArrayList<>();

        playerHand.add(new Card("Spade", 4));
        playerHand.add(new Card("Diamond", 4));
        playerHand.add(new Card("Club", 2));


        int resultNum=ThreeCardLogic.evalPPWinnings(playerHand,10);
        assertEquals(10,resultNum);
    }
    @Test
    void testHighCardWinnings(){
        ArrayList<Card> playerHand=new ArrayList<>();

        playerHand.add(new Card("Spade", 4));
        playerHand.add(new Card("Diamond", 9));
        playerHand.add(new Card("Club", 2));

        int resultNum=ThreeCardLogic.evalPPWinnings(playerHand,10);
        assertEquals(0,resultNum);
    }







}
