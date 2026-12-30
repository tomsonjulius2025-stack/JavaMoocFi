/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author jjt
 */
public class Item {
    private String itemName;
    private int itemWeight;
    
    public Item(String item , int weight){
        this.itemName = item;
        this.itemWeight= weight;
    }
    
    public String getName(){
        return this.itemName;
    }
    
    public int getWeight(){
        return this.itemWeight;
    }
    
    public String toString(){
        return this.itemName + "(" + this.itemWeight + " kg)"; 
    }
}
