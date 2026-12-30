/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import java.util.Scanner;
import java.util.ArrayList;

/**
 *
 * @author jjt
 */
public class UserInterface {

    private Scanner scanner;
    private ArrayList<String> birdsArray;

    public UserInterface(Scanner scanner) {
        this.scanner = scanner;
        this.birdsArray = new ArrayList<String>();

    }

    public void start() {
        ArrayList<String> observationCounts = new ArrayList<String>();

        while (true) {
            //asking for command;
            System.out.print("? ");
            String command = scanner.nextLine();

            //if the command was add;
            if (command.equals("Add")) {
                System.out.print("Name: ");
                String name = scanner.nextLine();

                System.out.print("Name in Latin: ");
                String latinName = scanner.nextLine();

                //adding the bird into the birds array
                String bird = name + "," + latinName;
                birdsArray.add(bird);

            }

            if (command.equals("Quit")) {
                break;
            }

            if (command.equals("Observation")) {

                System.out.print("Bird? ");
                String birdGuess = scanner.nextLine();
                observationCounts.add(birdGuess);

                //check if guess is in birdsArray
                boolean flag = false;
                for (int i = 0; i < birdsArray.size(); i++) {
                    if (birdsArray.get(i).contains(birdGuess)) {
                        flag = true;
                    }
                }
                if (flag == false) {
                    System.out.println("Not a bird!");
                }

            }

            if (command.equals("All")) {
                for (int i = 0; i < birdsArray.size(); i++) {
                    String[] array = birdsArray.get(i).split(",");
                    int count = 0;
                    for (int j = 0; j < observationCounts.size(); j++) {
                        if (array[0].equals(observationCounts.get(j))) {

                            count++;
                        }
                    }

                    System.out.println(array[0] + " (" + array[1] + "): " + count + " observations");
                }
            }

            if (command.equals("One")) {

                //asking user on bird;
                System.out.print("Bird?");
                String bird = scanner.nextLine();

                for (int i = 0; i < birdsArray.size(); i++) {
                    String[] array = birdsArray.get(i).split(",");
                    int count = 0;
                    for (int j = 0; j < observationCounts.size(); j++) {
                        if (array[0].equals(observationCounts.get(j))) {
                            count++;
                        }

                    }

                    System.out.println(array[0] + " (" + array[1] + ") " + count + "observations");
                    
                }
            }

        }
    }

}


