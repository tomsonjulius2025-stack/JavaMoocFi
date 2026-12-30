package notifier;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.Scene;
import javafx.scene.control.Label;


public class NotifierApplication extends Application{

    public void start(Stage window){
        TextField textField = new TextField();
        Label textField2 = new Label();
        Button button = new Button();
        button.setText("Update");
        
        //button set on action  process
        button.setOnAction((event) -> textField2.setText(textField.getText()));
        
        //making th vertical layout
        VBox vbox = new VBox();
        vbox.getChildren().add(textField);
        vbox.getChildren().add(button);
        vbox.getChildren().add(textField2);
        
        //giving the layout to the scenr
        Scene scene = new Scene(vbox);
        
        //lastly setting the scene into the stage;
        window.setScene(scene);
        window.show();
        
    }

    public static void main(String[] args) {
        System.out.println("Hello world!");
        launch(NotifierApplication.class);
    }

}
