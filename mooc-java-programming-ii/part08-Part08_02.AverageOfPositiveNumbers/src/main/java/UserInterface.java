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

    private final Scanner scanner;

    public UserInterface(Scanner scanner) {
        this.scanner = scanner;

    }

    public void start() {
        int sum =0;
        int count = 0;
        while (true) {
            int number = Integer.valueOf(scanner.nextLine());
            if (number == 0){
                break;
                
                
            }
            if(number > 0){
                sum+= number;
                count++;
            }
            
            
        }
        
        if(count == 0){
            System.out.println("Cannot calculate the average");
           
        }
        double average = 1.0*sum/count; 
        System.out.println(average);
    }

}
