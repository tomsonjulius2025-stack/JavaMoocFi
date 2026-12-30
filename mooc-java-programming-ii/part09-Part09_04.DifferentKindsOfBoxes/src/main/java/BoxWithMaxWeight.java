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
public class BoxWithMaxWeight extends Box{
    private ArrayList <Item> itemsArray;
    private int capacity;
    
    public BoxWithMaxWeight(int capacity){
        super();
        this.itemsArray = new ArrayList<>();
        this.capacity = capacity;
    }
    
    @Override
    public void add(Item item){
        int sum = 0;
        for (int i = 0; i < itemsArray.size(); i++){
            sum += itemsArray.get(i).getWeight();
        } 
        
        if(sum + item.getWeight() <= capacity  ){
            itemsArray.add(item);
        }
    }
    
   
}
