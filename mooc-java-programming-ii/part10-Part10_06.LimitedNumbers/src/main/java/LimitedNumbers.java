
import java.util.ArrayList;
import java.util.Scanner;

public class LimitedNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Integer> inputsArray = new ArrayList<>();
        while(true){
            int input = Integer.valueOf(scanner.nextLine());
            
            if(input < 0) {
                break;
            }
            inputsArray.add(input);
            
        }
        
        inputsArray.stream()
                .filter(input -> input>=1 && input <=5)
                .forEach(number -> System.out.println(number));
    }
}
