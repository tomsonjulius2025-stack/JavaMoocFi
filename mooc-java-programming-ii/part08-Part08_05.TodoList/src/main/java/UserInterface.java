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

    private Scanner scanner;
    private TodoList todoList;

    public UserInterface(TodoList list ,Scanner scanner) {
        this.scanner = scanner;
        this.todoList = list;
    }

    public void start() {
        while (true) {
            System.out.print("Command: ");
            String command = scanner.nextLine();

            if (command.equals("stop")) {
                break;
            }

            if (command.equals("add")) {
                System.out.print("To add: ");
                String toAdd = scanner.nextLine();

                todoList.add(toAdd);
            }

            if (command.equals("list")) {
                todoList.print();
            }
            
            if(command.equals("remove")){
                System.out.println("Which one is removed? ");
                int toRemove = Integer.valueOf(scanner.nextLine());
                
                todoList.remove(toRemove);
            }
        }
    }
}