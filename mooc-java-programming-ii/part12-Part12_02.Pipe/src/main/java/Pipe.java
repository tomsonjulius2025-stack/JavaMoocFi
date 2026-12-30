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
public class Pipe<T> {
    
    private ArrayList<T> pipeArrayList;
    
    public Pipe(){
        this.pipeArrayList = new ArrayList<>();
    }
    
    public void putIntoPipe(T value){
        pipeArrayList.add(value);
    }
    
    public T takeFromPipe(){
        if(pipeArrayList.size() == 0){
            return null;
        }
        T taken = pipeArrayList.get(0);
        pipeArrayList.remove(0);
        return taken;
        
    }
    
    public boolean isInPipe(){
        if(pipeArrayList.size() == 0){
            return false;
        }
        return true;
    }
}
