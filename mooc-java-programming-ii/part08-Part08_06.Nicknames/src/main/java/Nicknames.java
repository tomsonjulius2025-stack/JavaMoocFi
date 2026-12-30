
import java.util.HashMap;

public class Nicknames {

    public static void main(String[] args) {
        // Do the operations required here!
        
        //hashmap object creation
        HashMap<String, String> storage = new HashMap<>();
        
        //storage of names and nicknames
        storage.put("matthew", "matt");
        storage.put("michael", "mix");
        storage.put("arthut","artie");
        
        //geting mathews nickname and printing it
        System.out.println(storage.get("mathew"));
    }

}
