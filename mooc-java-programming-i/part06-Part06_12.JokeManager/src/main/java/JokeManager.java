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
public class JokeManager {
    private ArrayList<String> jokeList;
    
    public JokeManager(){
        this.jokeList = new ArrayList<String>();
    }
    
    public void addJoke(String joke){
        this.jokeList.add(joke);
    }
    
    public String drawJoke(){
        if(this.jokeList.size() == 0){
            return "Jokes are in short supply.";
        }
        return this.jokeList.get((int)(Math.random()*this.jokeList.size()));
    }             
     
    public void printJokes(){
        for (int i = 0; i < this.jokeList.size(); i++){
            System.out.println(this.jokeList.get(i));
        }
    }
    public ArrayList<String> jokeArray(){
        return this.jokeList;
    }
    public int jokeNumber(){
        int count = 0;
        for (int i = 0 ; i < jokeArray().size(); i++){
            count++;
        }
        return count;
    
    }
    
}
