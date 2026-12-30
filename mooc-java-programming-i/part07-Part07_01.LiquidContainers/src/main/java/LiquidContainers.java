
import java.util.Scanner;

public class LiquidContainers {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int second = 0;
        int first = 0;

        while (true) {

            System.out.print("First: " + first + "/100" + "\n" + "Second: " + second + "/100" + "\n");
            String input = scan.nextLine();
            System.out.println("");

            String[] inputArray = input.split(" ");

            if (input.contains(" ")) {
                String command = inputArray[0];
                int amount = Integer.valueOf(inputArray[1]);
                if (command.equals("add")) {
                    if (amount < 0) {
                        first = first;
                        continue;
                    }
                    if (first + amount > 100) {
                        first = 100;
                        continue;
                    }
                    first += amount;

                }

                if (command.equals("move")) {
                    if (first < amount) {
                        second += first;
                        first = 0;
                        continue;
                    }
                    if (amount + second > 100) {
                        second = 100;
                        first -= amount;
                        continue;

                    }
                    second += amount;
                    first -= amount;

                }

                if (command.equals("remove")) {
                    second -= amount;
                    if (second < 0) {
                        second = 0;
                    }

                }

            } else {
                String command = inputArray[0];
                if (command.equals("quit")) {
                    break;
                }
            }

        }
    }

}
