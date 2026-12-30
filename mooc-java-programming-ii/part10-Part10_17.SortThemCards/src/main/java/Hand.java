/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import java.util.ArrayList;

//import java.util.Collections;
import java.util.stream.Collectors;

/**
 *
 * @author jjt
 */
public class Hand implements Comparable<Hand> {

    private ArrayList<Card> cardsArray;
    

    public Hand() {
        this.cardsArray = new ArrayList<>();
    }

    public void add(Card card) {
        cardsArray.add(card);
    }

    public ArrayList<Card> getHand() {
        return this.cardsArray;
    }

    public void print() {
        cardsArray.stream()
                .forEach(c -> System.out.println(c));
    }

    public void sort() {
        this.cardsArray = cardsArray.stream()
                .sorted((c1, c2) -> c1.compareTo(c2))
//                .peek(c -> System.out.println(c))
                .collect(Collectors.toCollection(ArrayList::new));

    }

    @Override
    public int compareTo(Hand hand) {
        int handTotalValue = cardsArray.stream()
                .map(c -> c.getValue())
                .reduce(0, (previousSum, values) -> previousSum + values);

        int handComparedTotalValue = hand.getHand().stream()
                .map(c -> c.getValue())
                .reduce(0, (previousSum, values) -> previousSum + values);

        return handTotalValue - handComparedTotalValue;

    }

    public void sortBySuit() {
         this.cardsArray = cardsArray.stream()
                 .sorted(new BySuitInValueOrder())
                 .collect(Collectors.toCollection(ArrayList::new));
    }

}
