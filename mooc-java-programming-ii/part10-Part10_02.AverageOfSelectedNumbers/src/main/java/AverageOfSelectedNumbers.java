
import java.util.ArrayList;
import java.util.Scanner;

public class AverageOfSelectedNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // toteuta ohjelmasi tänne
        System.out.println("Input numbers, type end to stop.");
        ArrayList<String> inputArray = new ArrayList<>();
        while (true) {
            String input = scanner.nextLine();

            if (input.equals("end")) {
                break;
            }

            inputArray.add(input);
        }

        System.out.println("Print the average of negative numbers or the positive numbers? (n/p)");

        String decision = scanner.nextLine();
        if (decision.equals("n")) {

            double negativeAverage = inputArray.stream()
                    //convert the string into int
                    .mapToInt(string -> Integer.valueOf(string))
                    //filter negatives
                    .filter(number -> number < 0)
                    .average()
                    .getAsDouble();
            System.out.println("average of the numbers:" + "\n");
            System.out.println(negativeAverage);
        }
        if (decision.equals("p")) {
             double positiveAverage = inputArray.stream()
                     .mapToInt(input -> Integer.valueOf(input))
                     .filter(input ->  input >= 0)
                     .average()
                     .getAsDouble();
             System.out.println("average of the numbers: " + "\n");
             System.out.println(positiveAverage);
        }

    }
}
