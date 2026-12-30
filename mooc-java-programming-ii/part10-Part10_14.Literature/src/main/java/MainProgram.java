
import java.util.Scanner;
import java.util.HashMap;
import java.util.Set;

public class MainProgram {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HashMap <String, Integer> bookHash = new HashMap<>();

        while (true) {
            
            // asking the name of the book
            System.out.print("Input the name of the book, empty stops: ");
            String bookName = scanner.nextLine();
            if(bookName.equals("")){
                break;
            }
            
            
            //asking the age recomendation
            System.out.print("Input the age recommendation: ");
            int recomendedAge = Integer.valueOf(scanner.nextLine());
            
            // putting the new book into the hashmap
            bookHash.put(bookName, recomendedAge);
            

        }
        
        //the printing now
        System.out.println(bookHash.size() + " books in total." + "\n" + "\n" + "Books:");
        
        bookHash.keySet().stream()
                .sorted((k1,k2) -> bookHash.get(k1) - bookHash.get(k2))
                .forEach(key -> System.out.println(key + " (recommended for " + bookHash.get(key) + " year- olds or older)"));
                
    
        
    }

}
