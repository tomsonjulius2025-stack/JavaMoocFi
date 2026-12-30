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
public class Suitcase {
    private ArrayList<Item> itemsArray;
    private int maximumWeight;
    
    public Suitcase(int maximumWeight){
        this.maximumWeight = maximumWeight;
        this.itemsArray = new ArrayList<Item>();
    }
    
    public void addItem(Item item){
        int sum = 0;
        for (int i = 0; i < this.itemsArray.size(); i++){
            sum += this.itemsArray.get(i).getWeight();
        }
        
        if (sum + item.getWeight() <= this.maximumWeight){
            this.itemsArray.add(item);
        }
    }
    
    public String toString(){
        
        if(this.itemsArray.size() == 0){
            return "no items (0 kg)";
        }
        if (this.itemsArray.size() == 1){
            return "1 item (" + this.itemsArray.get(0).getWeight() + " kg)";
        }
       
        int sum = 0;
        int count = 0;
        for (int i = 0; i < this.itemsArray.size(); i++ ){
            sum += this.itemsArray.get(i).getWeight();
            count++;
        }
        return count + " items (" + sum + " kg)";
    }
    
    public void printItems(){
        for (int i = 0; i < this.itemsArray.size(); i++){
             System.out.println(this.itemsArray.get(i).toString());
        }
    }
    
    public int totalWeight(){
        int sum = 0;
        for (int i = 0; i < this.itemsArray.size(); i++){
            sum += this.itemsArray.get(i).getWeight();
        }
        return sum;

    }
    
    public Item heaviestItem(){
        if (this.itemsArray.size() == 0){
            return null;
        }
        
        Item heaviestItem = this.itemsArray.get(0);
        int heaviestWeight = this.itemsArray.get(0).getWeight();
        for (int i = 0; i < this.itemsArray.size(); i++){
            if (heaviestWeight < this.itemsArray.get(i).getWeight()){
                heaviestWeight = this.itemsArray.get(i).getWeight();
                heaviestItem = this.itemsArray.get(i);
            }
        }
        return heaviestItem;
    }
}
