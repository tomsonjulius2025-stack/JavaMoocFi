/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import java.util.ArrayList;

/**
 *
 * @author jjt
 */
public class Hold {

    private int maximumWeight;
    private ArrayList<Suitcase> suitcaseArray;

    public Hold(int maxWeight) {
        this.maximumWeight = maxWeight;
        this.suitcaseArray = new ArrayList<Suitcase>();
    }

    public int suitcasesWeight() {
        int sum = 0;
        for (int i = 0; i < this.suitcaseArray.size(); i++) {
            sum += this.suitcaseArray.get(i).totalWeight();
        }
        return sum;
    }

    public void addSuitcase(Suitcase suitcase) {
        if (suitcase.totalWeight() + suitcasesWeight() <= this.maximumWeight) {
            this.suitcaseArray.add(suitcase);
        }
    }

    public String toString() {

        return this.suitcaseArray.size() + " suitcases (" + suitcasesWeight() + " kg)";
    }
    
    public void printItems(){
        for (int i = 0; i < this.suitcaseArray.size(); i ++){
            this.suitcaseArray.get(i).printItems();
        }
    }
}
