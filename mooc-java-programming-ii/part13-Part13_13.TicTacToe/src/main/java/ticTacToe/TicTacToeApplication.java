package ticTacToe;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.layout.BorderPane;
import javafx.scene.control.Label;
import javafx.scene.text.Font;
import javafx.scene.Scene;


public class TicTacToeApplication extends Application{
    

    public void start(Stage window){
        LayoutClass layoutClass = new LayoutClass();
        BorderPane layout = (BorderPane)layoutClass.layoutGrid();
        
        
        
        Scene scene = new Scene(layout,400,300);
        
        window.setScene(scene);
        window.show();
        
        
    }
    
    public static void main(String[] args) {
        System.out.println("Hello world!");
        Application.launch(TicTacToeApplication.class);
    }

}
