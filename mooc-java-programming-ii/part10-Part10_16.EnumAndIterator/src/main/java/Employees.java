/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
/**
 *
 * @author jjt
 */
public class Employees {
    private ArrayList<Person> employees;
    
    public Employees(){
        this.employees = new ArrayList<>();
    }
    
    public void add(Person personToAdd){
        employees.add(personToAdd);
    }
    
    public void add(List<Person> peopleToAdd){
//        for (int i= 0; i < peopleToAdd.size(); i++){
//            employees.add(peopleToAdd.get(i));
//        }

          peopleToAdd.stream()
                  .forEach(p -> employees.add(p));
                  
        
    }
    
    public void print(){
            Iterator <Person> iterator = employees.iterator();
            
            while(iterator.hasNext()){
                Person person = iterator.next();
                System.out.println(person);
                
            }
    }
    
    public void print(Education education){
        Iterator <Person > iterator = this.employees.iterator();
        
        //print person whose education is education
        while(iterator.hasNext()){
            Person next = iterator.next();
            if(next.getEducation().equals(education)){
                System.out.println(next);
            }
        }
    }
    
    public void fire(Education education){
        Iterator <Person> iterator = employees.iterator();
        
        while (iterator.hasNext()){
            Person person = iterator.next();
            if(person.getEducation() == education ){
                iterator.remove();
            }
        }
    }
}
