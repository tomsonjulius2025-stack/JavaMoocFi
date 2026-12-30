package title;
import javafx.application.Application;
import javafx.stage.Stage;


public class UserTitle extends Application{

    
    public void start(Stage window){
        Parameters params = getParameters();
        
        //setting title of the window stage 
        window.setTitle(params.getNamed().get("title"));
        window.show();
    }
    

}
 