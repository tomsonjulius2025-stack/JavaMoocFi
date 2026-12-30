package buttonandtextfield;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.scene.Scene;

public class ButtonAndTextFieldApplication  extends Application{


    @Override
    public void start(Stage window){
        //creating a button control object
        Button button = new Button();
       button.setText("ClickThebutton");
       
       //creating a textfield object
       TextField textField = new TextField();
       textField.setText("Enter text line");
       
       //setting  a layout for the coontrols
       FlowPane flowPane = new FlowPane();
       flowPane.getChildren().add(button);
       flowPane.getChildren().add(textField);
       
       //placing the layout into the scene
       Scene scene = new Scene(flowPane);
       
       //finally placing the scene into a stage window
       window.setScene(scene);
       window.show();
        
    }
    public static void main(String[] args) {
        System.out.println("Hello world!");
    }

}
