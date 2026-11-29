package edu.uic.cs342.poker.gamelogic;


import edu.uic.cs342.poker.model.Card;

import java.util.ArrayList;
import java.util.Arrays;

public class ThreeCardLogic {

    public static int[] getValues(ArrayList<Card> hand) {
        if (hand == null) {
            throw new IllegalArgumentException("Hand is empty");
        }
        if (hand.size() != 3) {
            throw new IllegalArgumentException("Hand needs to contain at least 3 cards");
        }
        int[] values = new int[3];
        values[0] = hand.get(0).getValue();
        values[1] = hand.get(1).getValue();
        values[2] = hand.get(2).getValue();

        Arrays.sort(values);
        return values;


    }

    public static int evalHand(ArrayList<Card> hand) {
        int[] values = getValues(hand);

        boolean flush = false;
        boolean straight = false;
        boolean pair = false;
        boolean threeOfAKind = false;

        String handTypeCard0 = hand.get(0).getCardType();
        String handTypeCard1 = hand.get(1).getCardType();
        String handTypeCard2 = hand.get(2).getCardType();

        if (handTypeCard0.equals(handTypeCard1) && handTypeCard1.equals(handTypeCard2)) {
            flush = true;
        }
        if (values[0] == values[1] - 1 && values[1] == values[2] - 1) {
            straight = true;
        }
        if (values[0] == 2 && values[1] == 3 && values[2] == 14) {
            straight = true;
        }
        if (values[0] == values[1] && values[1] == values[2]) {
            threeOfAKind = true;
        }
        if (values[0] == values[1] || values[1] == values[2]) {
            pair = true;
        }

        if (straight && flush) {
            return 5;
        } else if (threeOfAKind) {
            return 4;
        } else if (straight) {
            return 3;
        } else if (flush) {
            return 2;
        } else if (pair) {
            return 1;
        } else {
            return 0;
        }

    }

    public static int evalPPWinnings(ArrayList<Card> hand, int betAmount) {
        if (betAmount < 0) {
            throw new IllegalArgumentException("Invalid Amount");
        }

        int handVal = evalHand(hand);

        return switch (handVal) {
            case 5 -> betAmount * 40;
            case 4 -> betAmount * 30;
            case 3 -> betAmount * 6;
            case 2 -> betAmount * 3;
            case 1 -> betAmount;
            default -> 0;
        };

    }

    private static int[] getCompareValues(ArrayList<Card> hand, int handVal) {
        int[] values = getValues(hand);

        int low = values[0];
        int middle = values[1];
        int high = values[2];

        if (handVal == 5 || handVal == 3) {
            if (low == 2 && middle == 3 && high == 14) {
                return new int[]{3, 0, 0};
            } else {
                return new int[]{high, 0, 0};
            }

        } else if (handVal == 4) {
            return new int[]{values[2], 0, 0};
        } else if (handVal == 1) {
            if (low == middle) {
                return new int[]{low, high, 0};
            } else {
                return new int[]{middle, low, 0};
            }
        } else {
            return new int[]{high, middle, low};
        }


    }

    public static int compareHands(ArrayList<Card> dealer, ArrayList<Card> player) {
        int dealerVals = evalHand(dealer);
        int playerVals = evalHand(player);

        if (playerVals > dealerVals) {
            return 1;
        } else if (playerVals < dealerVals) {
            return -1;
        }

        int[] dealerValues= getCompareValues(dealer,dealerVals);
        int[] playerValues=getCompareValues(player, playerVals);

        for(int i=0;i<3;i++){
            if(playerValues[i] > dealerValues[i]){
                return 1;
            }else if(playerValues[i]< dealerValues[i]){
                return -1;
            }
        }

        return 0;

    }
}

