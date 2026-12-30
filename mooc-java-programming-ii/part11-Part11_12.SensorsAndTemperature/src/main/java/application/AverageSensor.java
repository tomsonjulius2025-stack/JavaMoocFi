/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package application;
import java.util.List;
import java.util.ArrayList;


/**
 *
 * @author jjt
 */
public class AverageSensor implements Sensor{
//    private boolean isOn;
    private List<Sensor> sensorList;
    private List<Integer> readings;
    
    public AverageSensor(){
//        this.isOn = true;
        this.sensorList = new ArrayList<>();
        this.readings = new ArrayList<>();
    }
    
    public boolean isOn(){
       int count = (int) sensorList.stream()
                .filter(s -> s.isOn() == true)
                .count();
       if (count < sensorList.size()){
           return false;
       }
       return true;
    }
    
    public void setOn(){
        for (int i = 0; i< sensorList.size(); i++){
            sensorList.get(i).setOn();
        }
    }
    
    public void setOff(){
        for (int i= 0; i < sensorList.size(); i++){
            sensorList.get(i).setOff();
        }
    }
    
    public int read(){
        if(isOn() == false|| sensorList.size() == 0){
            throw new IllegalStateException();
        }
        
        Double average = sensorList.stream()
                .mapToInt(s -> s.read())
                .average()
                .orElse(0.0);
        readings.add((int)Math.floor(average));
        return (int)Math.floor(average);
    }
    
    public void addSensor(Sensor toAdd){
        sensorList.add(toAdd);
    }
    public List<Integer> readings(){
        return readings;
    }
    
    
}
