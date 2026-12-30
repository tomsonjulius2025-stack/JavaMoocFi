/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import java.util.Scanner;
/**
 *
 * @author jjt
 */
public class UserInterface {
    private Scanner  scanner ;
    
    public UserInterface(Scanner scanner){
        this.scanner = scanner;    
    }
    
    public void start(){
        while(true){
           String stringNumber = scanner.nextLine();
           
           if(stringNumber.equals("end")){
               break;
           }
           int number = Integer.valueOf(stringNumber);
           System.out.println(number*number*number);
           
        }
    }
    
}
