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
public class Room {
    private ArrayList<Person> roomArray;
    
    public Room(){
        this.roomArray = new ArrayList<Person>();
    }
    public void add(Person person){
        getPersons().add(person);
    }
    public boolean isEmpty(){
        if(this.roomArray.size()== 0){
            return true;
        }
        return false;
    }
    public ArrayList<Person> getPersons(){
        return this.roomArray;
    }
    public Person shortest(){
        // if the room empty return null;
        if (getPersons().size() == 0) {
            return null;
        }
        Person shortestPerson = this.roomArray.get(0);
        int shortestHeight = this.roomArray.get(0).getHeight();
        for (int i = 0; i < getPersons().size(); i++){
           if (getPersons().get(i).getHeight() < shortestHeight){
               shortestHeight = getPersons().get(i).getHeight();
               shortestPerson = getPersons().get(i);
           }
        }
        return shortestPerson;
    }
    public Person take(){
        if (isEmpty()){
            return null;
        }
        Person shortest = shortest();
        getPersons().remove(shortest());
        return shortest;
    }
}
