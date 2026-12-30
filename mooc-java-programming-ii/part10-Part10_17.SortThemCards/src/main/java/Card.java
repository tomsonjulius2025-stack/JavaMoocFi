import java.util.HashMap;



public class Card implements Comparable<Card>{

    private int value;
    private Suit suit;

    public Card(int value, Suit suit) {
        if (value < 2 || value > 14) {
            throw new IllegalArgumentException("Card value must be in range 2...14.");
        }

        this.value = value;
        this.suit = suit;
    }
    
    //immplementing comparaable
    @Override
    public int compareTo(Card card ){
        HashMap <Suit, Integer> suitHash = new HashMap<>();
        suitHash.put(Suit.CLUB, 0);
        suitHash.put(Suit.DIAMOND, 1);
        suitHash.put(Suit.HEART, 2);
        suitHash.put(Suit.SPADE, 3);
                
        if(this.value- card.value > 0){
            return 1;
        }
        if (this.value - card.value < 0){
            return -1;
        }
        else{
            Suit mainOne = this.getSuit();
            Suit compared = card.getSuit();
            
            return suitHash.get(mainOne) - suitHash.get(compared);
        }
            
      
    }

    @Override
    public String toString() {
        String cardValue = "" + value;
        if(value == 11) {
            cardValue = "J";
        } else if (value == 12) {
            cardValue = "Q";
        } else if (value == 13) {
            cardValue = "K";
        } else if (value == 14) {
            cardValue = "A";
        }
        
        return suit + " " + cardValue;
    }

    public int getValue() {
        return value;
    }

    public Suit getSuit() {
        return suit;
    }
    
    
}
