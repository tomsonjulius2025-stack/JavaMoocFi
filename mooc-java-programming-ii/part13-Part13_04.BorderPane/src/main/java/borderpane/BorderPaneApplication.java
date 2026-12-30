package borderpane;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.layout.BorderPane;
import javafx.scene.control.Label;
import javafx.scene.Scene;


public class BorderPaneApplication extends Application{


    public void start(Stage window){
        //creating the layout
        BorderPane borderPane = new BorderPane();
        borderPane.setTop(new Label("NORTH"));
        borderPane.setBottom(new Label("SOUTH"));
        borderPane.setLeft(new Label("WEST"));
        borderPane.setRight(new Label("EAST"));
        borderPane.setCenter(new Label("CENTER"));
        
        //creating a scene for the layout
        Scene scene  = new Scene(borderPane);
        
        //passing the scene into the stage window
        window.setScene(scene);
        window.show();
    }
    
    public static void main(String[] args) {
        System.out.println("Hello world!");
        launch(BorderPaneApplication.class);
    }

}
