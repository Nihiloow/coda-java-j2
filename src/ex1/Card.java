package ex1;

import java.util.*;

public class Card implements Comparable<Card> {
    private String color;
    private int value;

    public Card(String color, int value) {
        this.color = color;
        this.value = value;
    }

    public String writeColor() {
        return " of " +  this.color;
    }

    public String toString() {
        if (this.value == 1) {
            return "Ace" + writeColor();
        }
        else if (this.value == 11) {
            return "Jack" + writeColor();
        }
        else if (this.value == 12) {
            return "Queen" + writeColor();
        }
        else if (this.value == 13) {
            return "King" + writeColor();
        }
        else {
            return this.value + writeColor();
        }
    }

    @Override
    public int compareTo(Card card) {
        if  (this.value > card.value) {
            return 1;
        }
        else if (this.value < card.value) {
            return -1;
        }
        else {
            return 0;
        }
    }

    public static Card generateRandomCard() {
        String[] allColors = {"HEART", "DIAMOND", "CLUB", "SPADE",};
        int randomColor =  new Random().nextInt(4);
        int randomValue =  new Random().nextInt(1, 14);
        return new Card(allColors[randomColor], randomValue);
    }

    public static void randomCards() {
        Card[] cards = new Card[10];
        for (int i = 0; i < 10; i++) {
            cards[i] = Card.generateRandomCard();
        }
        Arrays.sort(cards);
        for (int i = 0; i < 10; i++) {
            System.out.println(cards[i]);
        }
    }

}
