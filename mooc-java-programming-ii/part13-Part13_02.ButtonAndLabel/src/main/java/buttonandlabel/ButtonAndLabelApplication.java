package buttonandlabel;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.layout.FlowPane;
import javafx.scene.Scene;

public class ButtonAndLabelApplication extends Application{

    
    public void start(Stage window){
        //creating a label object;
        Label label = new Label();
        label.setText("labelText");
        
        //creating a button object;
        Button button = new Button();
        button.setText("clickTheButton");
        
        //creating a layout
        FlowPane flowpane = new FlowPane();
        flowpane.getChildren().add(label);
        flowpane.getChildren().add(button);
        
        //creating the scene and passing the layout into it
        Scene scene = new Scene(flowpane);
        
        //passing the scene into a stage window
        window.setScene(scene);
        window.show();
        
    }
    public static void main(String[] args) {
        System.out.println("Hello world!");
        launch(ButtonAndLabelApplication.class);
    }

}
