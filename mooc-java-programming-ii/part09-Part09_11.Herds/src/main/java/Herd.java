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
public class Herd implements Movable {
    private ArrayList<Movable> herd;
    
    public Herd(){
        this.herd = new ArrayList<>();
    }
    
    
    @Override
    public void move(int dx, int dy){
        for (int i =0; i < herd.size(); i++){
            herd.get(i).move(dx, dy);
        }
    }
    
    public void addToHerd(Movable movable){
        herd.add(movable);
    }
    
    @Override
    public String toString(){
        String returned = "";
        for (int i =0; i < herd.size(); i++){
            returned += herd.get(i).toString() + "\n";
        }
        return returned;
        
    }
}
