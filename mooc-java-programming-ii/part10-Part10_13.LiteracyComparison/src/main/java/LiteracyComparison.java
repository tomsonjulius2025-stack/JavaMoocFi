
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

public class LiteracyComparison {
    
    public static void main(String[] args) {
        ArrayList <String> rows = new ArrayList<>();
        
        try {
            Files.lines(Paths.get("literacy.csv"))
                    .map(row -> row.split(","))
                    .sorted( (p1,p2) -> Double.compare(Double.valueOf(p1[5]), Double.valueOf(p2[5])))
                    .forEach(p -> System.out.println(p[3].trim() + " (" + p[4].trim() + "), " + p[2].split(" ")[1] + ", " + p[5].trim() ));
                    
        }catch(Exception e){
            
        }
    }
}
