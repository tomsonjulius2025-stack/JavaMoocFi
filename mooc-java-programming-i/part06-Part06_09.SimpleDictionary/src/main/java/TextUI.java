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
public class TextUI {

    private Scanner scanner;
    private SimpleDictionary theDictionary;

    public TextUI(Scanner scanner, SimpleDictionary dictionary) {
        this.scanner = scanner;
        this.theDictionary = dictionary;
    }

    public void start() {
        while (true) {
            System.out.print("Command: ");
            String command = scanner.nextLine();

            if (command.equals("end")) {
                break;
            }
            if (command.equals("search")){
                System.out.print("To be translated:");
                String toBeTranslated = scanner.nextLine();
               
                System.out.println("Translation: " + this.theDictionary.translate(toBeTranslated));
            }
            if (command.equals("add")) {
                System.out.print("Word: ");
                String word = scanner.nextLine();
                System.out.println("Translation: ");
                String translation = scanner.nextLine();

                this.theDictionary.add(word, translation);

            } else {
                System.out.println("Unknown command");
                
            }
        }
        System.out.println("Bye bye!");
        
    }
    
   
}
