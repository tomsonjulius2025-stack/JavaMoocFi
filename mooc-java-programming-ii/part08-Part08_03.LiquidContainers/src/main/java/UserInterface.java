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
    private Container first;
    private Container second;

    public UserInterface(Scanner scanner) {
        this.scanner = scanner;
        this.first = new Container();
        this.second = new Container();
    }

    public void start() {

        while (true) {
            System.out.println("First: " + first.getVolume() + "/100" + "\n" + "Second: " + second.getVolume() + "/100");
            String desired = scanner.nextLine();
            if (desired.equals("quit")) {
                
                break;
            }
            String[] array = desired.split(" ");

            String command = array[0];
            int amount = Integer.valueOf(array[1]);

            // asking command from the user;
            

            if (command.equals("add")) {
                first.add(amount);
            }

            if (command.equals("remove")) {
                second.remove(amount);
            }

            if (command.equals("move")) {
                if (first.getVolume() < amount) {
                    second.add(first.getVolume());
                    first.remove(first.getVolume());

                } else {
                    first.remove(amount);
                    second.add(amount);
                }      
            }
        }
    }
}
