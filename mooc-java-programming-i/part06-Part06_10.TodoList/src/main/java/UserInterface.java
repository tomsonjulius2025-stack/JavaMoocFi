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
    private TodoList tasks;
    private Scanner scanner;
    
    public UserInterface(TodoList list , Scanner scanner){
        this.tasks = list;
        this.scanner = scanner;
        
    }
    
    public void start(){
        while (true){
            System.out.print("Command: ");
            String command = scanner.nextLine();
            if (command.equals("stop")){
                break;
            }
            
            
            if(command.equals("add")){
                System.out.print("To add: ");
                String toAdd = scanner.nextLine();
                this.tasks.add(toAdd);
                
            }
            if(command.equals("list")){
                this.tasks.print();
            }
            if(command.equals("remove")){
                System.out.println("Which one is removed? ");
                int removed = Integer.valueOf(scanner.nextLine());
                this.tasks.remove(removed);
            }
            
           
            
        }
    }
}
