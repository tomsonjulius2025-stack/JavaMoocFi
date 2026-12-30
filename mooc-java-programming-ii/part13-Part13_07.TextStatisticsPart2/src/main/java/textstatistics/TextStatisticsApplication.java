package textstatistics;
import javafx.application.Application;
//import static javafx.application.Application.launch;
import javafx.stage.Stage;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.Scene;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import java.util.Arrays;



public class TextStatisticsApplication extends Application{ 


    @Override
    public void start(Stage window){
        //creating the main layout plane BorderPane
        BorderPane borderPane = new BorderPane();
        
        //creatinf a hbox object layout
        HBox hbox = new HBox();
        hbox.setSpacing(10);
        
        Label letters = new Label();
        letters.setText("Letters: 0");
        
        Label words = new Label();
        words.setText("Words: 0");
        
        Label longest = new Label();
        longest.setText("The longest word is: ");
        
        
        hbox.getChildren().add(letters);
        hbox.getChildren().add(words);
        hbox.getChildren().add(longest);
        
        TextArea textArea = new TextArea();
        
        //incase of change in the text area;
        textArea.textProperty().addListener((change, oldValue, newValue) -> {
            int characters = newValue.length();
            String []parts = newValue.split(" ");
            int wrds = parts.length;
            String longst = Arrays.stream(parts)
                    .sorted((s1,s2) -> s2.length()- s1.length())
                    .findFirst()
                    .get();
            
            words.setText("Words: " + wrds);
            longest.setText("The longest word is: " + longst);
            letters.setText("Letters: " + characters);
            
        });
        
        borderPane.setBottom(hbox);
        borderPane.setCenter(textArea);
        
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
    