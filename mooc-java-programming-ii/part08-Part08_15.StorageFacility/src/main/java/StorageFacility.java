/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/**
 *
 * @author jjt
 */
public class StorageFacility {

    HashMap<String, ArrayList> hashmap;
    ArrayList<String> arrayList;

    public StorageFacility() {
        this.hashmap = new HashMap<>();
        this.arrayList = new ArrayList<>();
    }

    public void add(String unit, String item) {
        if (hashmap.containsKey(unit)) {
            hashmap.get(unit).add(item);
        } else {
            ArrayList tempo = new ArrayList<String>();
            tempo.add(item);
            hashmap.put(unit, tempo);
        }
    }

    public ArrayList<String> contents(String storageUnit) {
        if (hashmap.containsKey(storageUnit)) {
            return hashmap.get(storageUnit);
        }
        return new ArrayList<String>();
    }
    
    public void remove(String storageUnit, String item){
        if(hashmap.containsKey(storageUnit) && hashmap.get(storageUnit).size()> 0){
            hashmap.get(storageUnit).remove(item);
            if(hashmap.get(storageUnit).size() == 0){
                hashmap.remove(storageUnit);
            }
        }
    }
    
    public ArrayList<String> storageUnits(){
        ArrayList<String> names = new ArrayList<>();
       for (String key : hashmap.keySet()){
           if((hashmap.get(key).size() > 0)){
               names.add(key);
           }
       }
       return names;
       
    }
    
    
}
