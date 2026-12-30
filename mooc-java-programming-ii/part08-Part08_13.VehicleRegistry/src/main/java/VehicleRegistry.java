/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import java.util.HashMap;
import java.util.Set;
import java.util.ArrayList;
/**
 *
 * @author jjt
 */
public class VehicleRegistry {
    private HashMap< LicensePlate, String> veichle;
    
    public VehicleRegistry(){
        this.veichle = new HashMap<>();
        
        //checking if lisence plate has an owner;
        
    }
    
    public boolean add(LicensePlate licencePlate, String owner){
        if(!(veichle.containsKey(licencePlate))){
            veichle.put(licencePlate, owner);
            return true;
        }
        return false;
        
    }
    
    public String get(LicensePlate licencePlate){
        if(!(veichle.containsKey(licencePlate))){
            return null;
        }
        return veichle.get(licencePlate);
    }
    
    public boolean remove(LicensePlate licencePlate){
        if(veichle.containsKey(licencePlate)){
            veichle.remove(licencePlate);
            return true;
        }
        return false;
    }
    
    public void printLicensePlates(){
        for(LicensePlate key: veichle.keySet()){
            System.out.println(key);
        }
    }
    
    public void printOwners(){
        ArrayList< String> tempo = new ArrayList<>();
        //Set keys = veichle.keySet();
        for(LicensePlate key : veichle.keySet() ){
            if(tempo.contains(veichle.get(key))){
                continue;
            }
            tempo.add(veichle.get(key));
        }
        for (int i = 0; i < tempo.size(); i ++){
            System.out.println(tempo.get(i));
        }
        
    }
}
