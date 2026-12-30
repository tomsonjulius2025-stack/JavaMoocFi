
import java.util.ArrayList;
import java.util.Random;

public class LotteryRow {

    private ArrayList<Integer> numbers;

    public LotteryRow() {
        // Draw the numbers when the LotteryRow is created
        this.numbers = new ArrayList<>();

        this.randomizeNumbers();
    }

    public ArrayList<Integer> numbers() {
        return this.numbers;
    }

    public void randomizeNumbers() {
        // Initialize the list for numbers
        this.numbers = new ArrayList<>();
        // Implement the random number generation here
        // the method containsNumber is probably useful
        Random random = new Random();
        int count = 0;

        while (count < 7) {

            int luckyNumber = 1 + random.nextInt(40);
            if (numbers.size() == 0 || containsNumber(luckyNumber) == false) {
                numbers.add(luckyNumber);
                count++;
            }
            
        }
    }

    public boolean containsNumber(int number) {
        // Check here whether the number is among the drawn numbers
        return numbers.contains(number);

    }
}
