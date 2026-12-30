package application;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.layout.BorderPane;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.control.Label;
import javafx.scene.Scene;


public class JokeApplication extends Application{

    public void start(Stage window){
        //main borderPane layout has 3 buttons and one stackpane layout
        BorderPane borderPane = new BorderPane();
       
        Button jokeButton = new Button();
        jokeButton.setText("Joke");
        
        Button answerButton = new Button();
        answerButton.setText("Answer");
        
        Button explanationButton = new Button();
        explanationButton.setText("Explanation");
        
        borderPane.setTop(answerButton);
        borderPane.setLeft(jokeButton);
        borderPane.setRight(explanationButton);
        
        StackPane stackPane1 = createView("What do you call a bear with no teeth?");
        StackPane stackPane2 = createView("A gummy bear.");
        StackPane stackPane3 = createView("While a candy gummy bear obviously lacks actual teeth, it is just sweet play on words.");
        
        borderPane.setCenter(stackPane1);
        
        //changing of layouts  at the center.
        jokeButton.setOnAction(e -> {
            borderPane.setCenter(stackPane1);
        });
        answerButton.setOnAction(e -> {
           borderPane.setCenter(stackPane2); 
        });
        explanationButton.setOnAction(e -> {
            borderPane.setCenter(stackPane3);
        });
                
        Scene scene1 = new Scene(borderPane);
        //setting windows
        window.setScene(scene1);
        window.show();
        
        
        
        
        
    }
    
    private StackPane createView(String labelText){
        StackPane stackPane = new StackPane();
        Label label = new Label();
        label.setText(labelText);
        
        stackPane.getChildren().add(label);
        
        return stackPane;
    }

    public static void main(String[] args) {
        System.out.println("Hello world!");
        Application.launch(JokeApplication.class);
    }
}
