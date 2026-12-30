
import java.util.Scanner;

public class LiquidContainers2 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Container first = new Container();
        Container second = new Container();

        while (true) {
            System.out.print("First: " + first.toString() +  "\n" + "Second: " + second.toString() +"\n");

            String input = scan.nextLine();
            if (input.equals("quit")) {
                break;
            }
            String[] inputArray = input.split(" ");

            if (input.contains(" ")) {
                String command = inputArray[0];
                int amount = Integer.valueOf(inputArray[1]);
                if (command.equals("add")) {
                    first.add(amount);

                }

                if (command.equals("remove")) {
                    second.remove(amount);

                }

                if (command.equals("move")) {
                    int previouslyFirst = first.contains();
                    first.remove(amount);
                    if (previouslyFirst < amount) {
                        second.add(previouslyFirst);
                    } else {
                        second.add(amount);
                    }
                }

            }
        }

    }
}
