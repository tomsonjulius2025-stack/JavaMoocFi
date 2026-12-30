/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
//import java.util.Scanner;

/**
 *
 * @author jjt
 */
//public class UserInterface {
//
//    private Scanner scanner;
//    private FileHandler filehandler;
//
//    public UserInterface(Scanner scanner) {
//        this.scanner = scanner;
//    }
//
//    public void start() {
//        while (true) {
//            System.out.println("File to read: ");
//            String fileName = scanner.nextLine();
//
//            //commands printing
//            System.out.println("Commands:" + "\n" + "list - lists the recipes" + "\n" + "stop - stops the program" + "\n" + "find name - searches recipes by name" + "\n" + "find cooking time - searches recipes by cooking time" + "\n" + "find ingredient - searches recipes by ingredient");
//            System.out.println("");
//            
//            System.out.println("Enter command: ");
//            String command = scanner.nextLine();
//            System.out.println("");
//            
//            
//
//            if (command.equals("list")) {
//                
//                FileHandler fileHandler = new FileHandler(fileName);
//                fileHandler.listRecipes();
//                System.out.println("");
//                
//            }
//            
//            if(command.equals("stop")){
//                break;
//            }
//            
//            if(command.equals("find name")){
//                System.out.println("Searched word: ");
//                String searched = scanner.nextLine();
//                System.out.println("");
//                
//                FileHandler fileHandler = new FileHandler(fileName);
//                fileHandler.listRecipesByName(searched);
//            }
//            
//            if(command.equals("find cooking time")){
//                
//                System.out.println("Max cooking time: ");
//                Integer timeLimit = Integer.valueOf(scanner.nextLine());
//                System.out.println("");
//                
//                FileHandler fileHandler  =  new FileHandler(fileName);
//                fileHandler.listRecipesByTime(timeLimit);
//                System.out.println("");
//            }
//            
//            if(command.equals("find ingredient")){
//                System.out.println("Ingredient: ");
//                String ingredient = scanner.nextLine();
//                System.out.println("");
//                
//                FileHandler fileHandler = new FileHandler(fileName);
//                fileHandler.listRecipesByIngredient(ingredient);
//                System.out.println("");
//            }
//        }
//
//    }
//}
import java.nio.file.*;
import java.util.Scanner;
import java.util.ArrayList;

public class UserInterface {

    private ArrayList<String> stringArray;
    private Scanner scanner;

    public UserInterface(Scanner scanner) {
        this.scanner = scanner;
        this.stringArray = new ArrayList<String>();
    }

    public void start() {

        //getting the file name from the user 
        System.out.print("File to read:");
        String fileName = scanner.nextLine();
        System.out.println("");

        //printing command to the from the user
        System.out.print("Commands:" + "\n" + "list - lists the recipes" + "\n" + "stop - stops the program" + "\n" + "find name - searches recipes by cooking time" + "\n" + "find cooking time - searches recipes by cooking time" + "\n" + "find ingredient - searches recipes by ingredient" + "\n");

        String allRows = "";
        try ( Scanner scann = new Scanner(Paths.get(fileName))) {
            while (scann.hasNextLine()) {
                String row = scann.nextLine();

                if (row.length() > 0) {
                    allRows += row + ",";
                }
                if (row.equals("") || !(scann.hasNextLine())) {

                    this.stringArray.add(allRows);
                    allRows = "";
                    continue;
                }
            }

        } catch (Exception e) {

        }
        while (true) {

            //getting the command from the user
            System.out.print("Enter command:");
            String command = scanner.nextLine();

            //reading the file process and each line
            if (command.equals("stop")) {
                break;
            }

            if (command.equals("list")) {
                System.out.println("Recipes:");

                for (int i = 0; i < stringArray.size(); i++) {
                    String[] array = this.stringArray.get(i).split(",");

                    System.out.println(array[0] + ", cooking time: " + array[1]);

                }
            }

            if (command.equals("find name")) {

                //ASK for search word
                System.out.print("Search word");
                String search = scanner.nextLine();
                System.out.println("");

                System.out.println("Recipes:");
                for (int i = 0; i < stringArray.size(); i++) {
                    if (stringArray.get(i).contains(search)) {
                        String[] array = stringArray.get(i).split(",");
                        System.out.println(array[0] + ", cooking time: " + array[1]);
                    }
                }

            }

            if (command.equals("find cooking time")) {

                //asking for limit time
                System.out.print("Max cooking time:");
                int limitTime = Integer.valueOf(scanner.nextLine());
                System.out.println("");

                System.out.println("Recipes:");
                for (int i = 0; i < stringArray.size(); i++) {
                    String[] array = stringArray.get(i).split(",");
                    if (Integer.valueOf(array[1]) <= limitTime) {
                        System.out.println(array[0] + ", cooking time: " + array[1]);
                    }
                }

            }

            if (command.equals("find ingredient")) {

                //ask ing user for ingredient
                System.out.println("Ingredient: ");
                String ingredient = scanner.nextLine();

                System.out.println("Recipes:");

                for (int i = 0; i < stringArray.size(); i++) {
                    String[] array = stringArray.get(i).split(",");
                    for (int j = 0; j < array.length; j++) {
                        if (array[j].equals(ingredient)) {

                            System.out.println(array[0] + ", cooking time: " + array[1]);
                            break;
                        }
                    }
                }

            }

        }

    }
}
