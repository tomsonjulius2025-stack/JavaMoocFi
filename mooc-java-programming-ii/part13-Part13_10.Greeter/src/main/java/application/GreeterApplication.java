package application;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.layout.GridPane;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.geometry.Insets;
import javafx.scene.layout.StackPane;
import javafx.scene.Scene;

public class GreeterApplication extends Application {

    public void start(Stage window) {
        //here is gridPane layout initiated and all its controls made;
        GridPane gridPane = new GridPane();
        Label label1 = new Label();
        label1.setText("Enter your name and start");
        TextField textField1 = new TextField();
        Button button1 = new Button();
        button1.setText("start");

        //grid pane wonders now and position assignments
        gridPane.setPrefSize(360, 180);
        gridPane.setAlignment(Pos.CENTER);
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        gridPane.setPadding(new Insets(20, 20, 20, 20));

        gridPane.add(label1, 0, 0);
        gridPane.add(textField1, 0, 1);
        gridPane.add(button1, 0, 2);

        //layout for the second scene. and its controls made
        StackPane stackPane = new StackPane();
        Label label2 = new Label();

        //magic for stackPane
        stackPane.setPrefSize(360, 180);
        stackPane.setAlignment(Pos.CENTER);
        stackPane.getChildren().add(label2);

        //Scenes
        Scene scene1 = new Scene(gridPane);
        Scene scene2 = new Scene(stackPane);

        // when button is clicked
        button1.setOnAction(e -> {
            label2.setText("Welcome " + textField1.getText() + "!");
            window.setScene(scene2);
        });

        //setting and showing the window.
        window.setScene(scene1);
        window.show();

    }

    public static void main(String[] args) {
        System.out.println("Hellow world! :3");
        Application.launch(GreeterApplication.class);
    }
}
