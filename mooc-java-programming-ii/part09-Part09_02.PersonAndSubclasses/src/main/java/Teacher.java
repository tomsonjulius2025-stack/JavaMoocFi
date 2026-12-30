/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author jjt
 */
public class Teacher extends Person{
    private int salary;
    
    public Teacher(String name , String location , int salary){
        super(name, location);
        this.salary = salary;
    }
    
    public String toString(){
        return super.toString() + "\n" + "  " + "salary " + this.salary + " euro/month";
    }
    
    
}
