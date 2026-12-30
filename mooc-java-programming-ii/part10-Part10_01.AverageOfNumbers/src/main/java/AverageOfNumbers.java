
import java.util.ArrayList;
import java.util.Scanner;
import java.util.stream.*;


public class AverageOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Write your program here
        
        ArrayList<String> inputArray = new ArrayList<>();
        System.out.println("Input numbers, type end to stop.");
        while(true){
            String input = scanner.nextLine();
            
            if(input.equals("end")){
               
                break;
                
            }
            inputArray.add(input)    ;
            
            
            
        }
        
        //now implementation of the stream method to find average;
        double average = inputArray.stream()
                .mapToInt(string ->Integer.valueOf(string))
                .average()
                .getAsDouble();
        
        System.out.println("average of the numbers: " + average);
        
             
        
        
    }       
        
        

    
}
