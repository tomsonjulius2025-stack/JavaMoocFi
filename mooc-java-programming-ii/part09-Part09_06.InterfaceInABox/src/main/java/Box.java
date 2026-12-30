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
public class Box implements Packable{
    private double maxWeight;
    private ArrayList<Packable> packed;
   //constructor
    public Box(double maxWeight){
        this.maxWeight = maxWeight;
        this.packed = new ArrayList<>();
    }
    
    public void add(Packable pack){
        double sum = weight();
        
        if(pack.weight() + sum  <= maxWeight){
            packed.add(pack);
        }
    }
    
    public double weight(){
        double sum = 0;
        
        for (int i = 0; i < packed.size(); i++){
            sum += packed.get(i).weight();
        }
        return sum;
    }
    
    @Override
    public String toString(){
        return "Box: " + packed.size() + " items, total weight " + weight() + " kg"; 
    }
}
