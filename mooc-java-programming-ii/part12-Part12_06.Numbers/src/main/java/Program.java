
import java.util.Random;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("How many random numbers should be printed?");
        int numbersCount = Integer.valueOf(scanner.nextLine());
        Random luckyNumber = new Random();
        int count = 0;
        while(count < numbersCount){
            int randomNumber = luckyNumber.nextInt(11
            );
            System.out.println(randomNumber);
            count++;
        }
        
        
        
        
        
    }

}
