package textstatistics;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.Scene;



public class TextStatisticsApplication extends Application{ 


    public void start(Stage window){
        //creating the main layout plane BorderPane
        BorderPane borderPane = new BorderPane();
        
        //creatinf a hbox object layout
        HBox hbox = new HBox();
        hbox.setSpacing(10);
        hbox.getChildren().add(new Label("Letters: 0"));
        hbox.getChildren().add(new Label("Words: 0"));
        hbox.getChildren().add(new Label("The longest word is:"));
        
        borderPane.setBottom(hbox);
        borderPane.setCenter(new TextArea());
        
        //give the layout to the scene
        Scene  scene =  new Scene(borderPane);
        
        //set the stage with the scene
        window.setScene(scene);
        window.show();
        
    }
    
    public static void main(String[] args) {
        System.out.println("Hello world!");
        launch(TextStatisticsApplication.class);
    }

}
