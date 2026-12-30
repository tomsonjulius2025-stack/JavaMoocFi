package application;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.GridPane;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.Scene;

public class MultipleViews extends Application {

    public void start(Stage window) {
        //borderPane layout for the firs scene
        BorderPane borderPane = new BorderPane();

        //vbox layout for the second scene
        VBox vbox = new VBox();

        //gridpane layout for the third sscene;
        GridPane gridPane = new GridPane();

        //crating textfield and button for border Pane and adding them to their layout;
        Button button1 = new Button();
        button1.setText("To the second view!");

        Label label1 = new Label();
        label1.setText("First View!");

        borderPane.setCenter(button1);
        borderPane.setTop(label1);

        //creating button and textfield for vbox layout and adding them to their layout
        Button button2 = new Button();
        button2.setText("To the third view!");

        Label label2 = new Label();
        label2.setText("Second view!");

        vbox.getChildren().add(button2);
        vbox.getChildren().add(label2);

        //creating button and text field for a gridPane layout and adding them to their layout
        Button button3 = new Button();
        button3.setText("To the first view!");

        Label label3 = new Label();
        label3.setText("Third view!");

        gridPane.add(label3, 0, 0);
        gridPane.add(button3, 1, 1);

        
        //lastly adding them layouts to the scenes
        
        Scene scene1 = new Scene(borderPane);
        Scene scene2 = new Scene(vbox);
        Scene scene3 = new Scene(gridPane);
        
        
        //setting actions when buttons clicked
        button1.setOnAction(e -> {
            window.setScene(scene2);
        });
        
        button2.setOnAction(e-> {
            window.setScene(scene3);
        });
        
        button3.setOnAction(e -> {
            window.setScene(scene1);
        });
        
        //by default window is window of scene 1
        window.setScene(scene1);
        window.show();
    }

    public static void main(String[] args) {
        System.out.println("Hello world!");
        Application.launch(MultipleViews.class);
    }

}
