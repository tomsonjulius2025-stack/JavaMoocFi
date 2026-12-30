/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import java.util.HashMap;
/**
 *
 * @author jjt
 */
public class IOU {
    private HashMap < String, Double> hashmap;
    
    public IOU (){
        this.hashmap = new HashMap<>();
    }
    
    public void setSum(String toWhom, double amount){
        hashmap.put(toWhom,amount);
    }
    
    public double howMuchDoIOweTo(String toWhom){
        if(hashmap.containsKey(toWhom)){
           return hashmap.get(toWhom); 
        }
        return 0.0;
    }
}
