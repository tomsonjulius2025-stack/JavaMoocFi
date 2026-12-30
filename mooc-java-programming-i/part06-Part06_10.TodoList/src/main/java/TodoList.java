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
public class TodoList {
    private ArrayList<String> taskArray;
    
    public TodoList(){
        this.taskArray = new ArrayList<String>();
    }
    
    public void add(String task){
        this.taskArray.add(task);
    }
    
    public void print(){
        
        for (int i = 0; i < this.taskArray.size(); i++){
            System.out.println(i+1 + ": " + this.taskArray.get(i));
        }
    }
    
    public void remove(int number){
        this.taskArray.remove(number-1);
    }
}
