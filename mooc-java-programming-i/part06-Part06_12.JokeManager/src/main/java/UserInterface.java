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

    private JokeManager jokeManage;
    private Scanner scanner;

    public UserInterface(JokeManager jokeManager, Scanner scanner) {
        this.jokeManage = jokeManager;
        this.scanner = scanner;
    }
   

    public void start() {
         
        while (true) {
            System.out.println("Commands:" + "\n" + "1 - add a joke" + "\n" + "2 - draw a joke"
                    + "\n" + "X - stop");
            String reply = scanner.nextLine();
            if (reply.equals("X")) {
                break;
            }
            if (reply.equals("1")) {
                System.out.println("write a joke to be added:");
                String newJoke = scanner.nextLine();
                this.jokeManage.addJoke(newJoke);
            }    
            if (reply.equals("2")){
                if(this.jokeManage.jokeArray().size() == 0) {
                    System.out.println("Jokes are in short supply.");
                }
                System.out.println(this.jokeManage.drawJoke());
            }
            if(reply.equals("3")){
                this.jokeManage.printJokes();
            }
            
                        
                        
            
        }
    }
}
