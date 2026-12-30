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
public class ChangeHistory {
    private  ArrayList<Double> arrayList;
    
    public ChangeHistory(){
        this.arrayList = new ArrayList<>();
    }
    
    public void add(double status){
        arrayList.add(status);
    }
    
    public void clear(){
        arrayList.clear();
    }
    
    public String toString(){
        return arrayList.toString();
    }
    
    public double maxValue(){
        if(arrayList.size() > 0){
            double largest = arrayList.get(0);
            for (int i = 0; i < arrayList.size(); i++){
                if(arrayList.get(i) > largest){
                    largest = arrayList.get(i);
                }
            }
            return largest;
        }
        return 0.0;
    }
    
    public double minValue(){
        if(arrayList.size() > 0){
            double smallest = arrayList.get(0);
            for (int i = 0; i < arrayList.size(); i++){
                if(arrayList.get(i) < smallest ){
                    smallest = arrayList.get(i);
                }
            }
            return smallest;
        }
        return 0;
    }
    
    public double average(){
        if(arrayList.size() > 0){
            int count = 0; 
            double sum = 0.0;
            for (int i = 0; i < arrayList.size(); i++){
                sum+= arrayList.get(i);
                count++;
            }
            
            double average = sum/count;
            return average;
        }
        return 0;
    }
}
