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
public class Abbreviations {
    private HashMap <String, String> hashmap ;
    
    public Abbreviations(){
        this.hashmap = new HashMap<>();
    }
    
    public void addAbbreviation(String abbreviation, String explanation){
        hashmap.put(abbreviation, explanation);
    }
    
    public boolean hasAbbreviation(String abbreviation){
        abbreviation = abbreviation.toLowerCase();
        abbreviation = abbreviation.trim();
        if(hashmap.containsKey(abbreviation)){
            return true;
        }
        return false;
    }
        
    public String findExplanationFor(String abbreviation){
        return hashmap.get(abbreviation.toLowerCase().trim());
    }
}
