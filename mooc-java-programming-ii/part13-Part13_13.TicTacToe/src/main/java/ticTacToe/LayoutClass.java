/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ticTacToe;

import javafx.scene.Parent;
import javafx.scene.layout.GridPane;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.text.Font;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;

/**
 *
 * @author jjt
 */
public class LayoutClass {

    private Kitchen kitchen;
    private int count;

    public LayoutClass() {
        this.kitchen = new Kitchen();
        this.count = 0;
    }

    public Parent layoutGrid() {
        BorderPane borderLayout = new BorderPane();
        GridPane layout = new GridPane();

        layout.setAlignment(Pos.CENTER);
        layout.setVgap(5);
        layout.setHgap(5);
        layout.setPadding(new Insets(5, 5, 5, 5));

        //buttons
        Button button1 = new Button();
        button1.setFont(Font.font("Monospaced", 40));
        Button button2 = new Button();
        button2.setFont(Font.font("Monospaced", 40));
        Button button3 = new Button();
        button3.setFont(Font.font("Monospaced", 40));
        Button button4 = new Button();
        button4.setFont(Font.font("Monospaced", 40));
        Button button5 = new Button();
        button5.setFont(Font.font("Monospaced", 40));
        Button button6 = new Button();
        button6.setFont(Font.font("Monospaced", 40));
        Button button7 = new Button();
        button7.setFont(Font.font("Monospaced", 40));
        Button button8 = new Button();
        button8.setFont(Font.font("Monospaced", 40));
        Button button9 = new Button();
        button9.setFont(Font.font("Monospaced", 40));

        // label 
        Label topLabel = new Label();
        topLabel.setText("Turn: X");
        topLabel.setFont(Font.font("Monospaced", 10));

//        layout.add(topLabel, 0, 0);
        layout.add(button1, 0, 0);
        layout.add(button2, 0, 1);
        layout.add(button3, 0, 2);
        layout.add(button4, 1, 0);
        layout.add(button5, 1, 1);
        layout.add(button6, 1, 2);
        layout.add(button7, 2, 0);
        layout.add(button8, 2, 1);
        layout.add(button9, 2, 2);

        button1.setOnAction(e -> {
            if (button1.getText().equals("")) {
                button1.setText(kitchen.XandOGenerator());
                if (button1.getText().equals("X")) {
                    topLabel.setText("Turn: O");
                  
                } else {
                    topLabel.setText("Turn: X");
                   
                }
                  count++;

            }

            String b1 = button1.getText();
            String b2 = button2.getText();
            String b3 = button3.getText();
            String b4 = button4.getText();
            String b5 = button5.getText();
            String b6 = button6.getText();
            String b7 = button7.getText();
            String b8 = button8.getText();
            String b9 = button9.getText();
            boolean hasWon = (!b1.equals("") && b1.equals(b2) && b2.equals(b3)
                    || (!b1.equals("") && b1.equals(b4) && b4.equals(b7))
                    || (!b1.equals("") && b1.equals(b5) && b5.equals(b9))
                    || (!b3.equals("") && b3.equals(b5) && b5.equals(b7))
                    || (!b3.equals("") && b3.equals(b6) && b6.equals(b9))
                    || (!b2.equals("") && b2.equals(b5) && b5.equals(b8))
                    || (!b4.equals("") && b4.equals(b5) && b5.equals(b6))
                    || (!b7.equals("") && b7.equals(b8) && b8.equals(b9))) ;

            if(hasWon || count>= 9){
                topLabel.setText("The end!");
                button1.setDisable(true);
                button2.setDisable(true);
                button3.setDisable(true);
                button4.setDisable(true);
                button5.setDisable(true);
                button6.setDisable(true);
                button7.setDisable(true);

                button8.setDisable(true);
                button9.setDisable(true);
            }

        });
        button2.setOnAction(e -> {

            if (button2.getText().equals("")) {
                button2.setText(kitchen.XandOGenerator());
                if (button2.getText().equals("X")) {
                    topLabel.setText("Turn: O");
                    
                } else {
                    topLabel.setText("Turn: X");
                    
                }

                  count++;

            }

            String b1 = button1.getText();
            String b2 = button2.getText();
            String b3 = button3.getText();
            String b4 = button4.getText();
            String b5 = button5.getText();
            String b6 = button6.getText();
            String b7 = button7.getText();
            String b8 = button8.getText();
            String b9 = button9.getText();
            boolean hasWon = (!b1.equals("") && b1.equals(b2) && b2.equals(b3)
                    || (!b1.equals("") && b1.equals(b4) && b4.equals(b7))
                    || (!b1.equals("") && b1.equals(b5) && b5.equals(b9))
                    || (!b3.equals("") && b3.equals(b5) && b5.equals(b7))
                    || (!b3.equals("") && b3.equals(b6) && b6.equals(b9))
                    || (!b2.equals("") && b2.equals(b5) && b5.equals(b8))
                    || (!b4.equals("") && b4.equals(b5) && b5.equals(b6))
                    || (!b7.equals("") && b7.equals(b8) && b8.equals(b9))) ;

            if(hasWon || count>= 9){
                topLabel.setText("The end!");
                button1.setDisable(true);
                button2.setDisable(true);
                button3.setDisable(true);
                button4.setDisable(true);
                button5.setDisable(true);
                button6.setDisable(true);
                button7.setDisable(true);

                button8.setDisable(true);
                button9.setDisable(true);
            }
        });
        button3.setOnAction(e -> {

            if (button3.getText().equals("")) {
             
                button3.setText(kitchen.XandOGenerator());
                if (button3.getText().equals("X")) {
                    topLabel.setText("Turn: O");
                } else {
                    topLabel.setText("Turn: X");
                }

                  count++;

            }

            String b1 = button1.getText();
            String b2 = button2.getText();
            String b3 = button3.getText();
            String b4 = button4.getText();
            String b5 = button5.getText();
            String b6 = button6.getText();
            String b7 = button7.getText();
            String b8 = button8.getText();
            String b9 = button9.getText();
            boolean hasWon = (!b1.equals("") && b1.equals(b2) && b2.equals(b3)
                    || (!b1.equals("") && b1.equals(b4) && b4.equals(b7))
                    || (!b1.equals("") && b1.equals(b5) && b5.equals(b9))
                    || (!b3.equals("") && b3.equals(b5) && b5.equals(b7))
                    || (!b3.equals("") && b3.equals(b6) && b6.equals(b9))
                    || (!b2.equals("") && b2.equals(b5) && b5.equals(b8))
                    || (!b4.equals("") && b4.equals(b5) && b5.equals(b6))
                    || (!b7.equals("") && b7.equals(b8) && b8.equals(b9))) ;

            if(hasWon || count>= 9){
                topLabel.setText("The end!");
                button1.setDisable(true);
                button2.setDisable(true);
                button3.setDisable(true);
                button4.setDisable(true);
                button5.setDisable(true);
                button6.setDisable(true);
                button7.setDisable(true);

                button8.setDisable(true);
                button9.setDisable(true);
            }
        });
        button4.setOnAction(e -> {
            if (button4.getText().equals("")) {
               
                button4.setText(kitchen.XandOGenerator());
                if (button4.getText().equals("X")) {
                    topLabel.setText("Turn: O");
                } else {
                    topLabel.setText("Turn: X");
                }
                  count++;

            }

            String b1 = button1.getText();
            String b2 = button2.getText();
            String b3 = button3.getText();
            String b4 = button4.getText();
            String b5 = button5.getText();
            String b6 = button6.getText();
            String b7 = button7.getText();
            String b8 = button8.getText();
            String b9 = button9.getText();
            boolean hasWon = (!b1.equals("") && b1.equals(b2) && b2.equals(b3)
                    || (!b1.equals("") && b1.equals(b4) && b4.equals(b7))
                    || (!b1.equals("") && b1.equals(b5) && b5.equals(b9))
                    || (!b3.equals("") && b3.equals(b5) && b5.equals(b7))
                    || (!b3.equals("") && b3.equals(b6) && b6.equals(b9))
                    || (!b2.equals("") && b2.equals(b5) && b5.equals(b8))
                    || (!b4.equals("") && b4.equals(b5) && b5.equals(b6))
                    || (!b7.equals("") && b7.equals(b8) && b8.equals(b9))) ;

            if(hasWon || count>= 9){
                topLabel.setText("The end!");
                button1.setDisable(true);
                button2.setDisable(true);
                button3.setDisable(true);
                button4.setDisable(true);
                button5.setDisable(true);
                button6.setDisable(true);
                button7.setDisable(true);

                button8.setDisable(true);
                button9.setDisable(true);
            }
        });
        button5.setOnAction(e -> {
            if (button5.getText().equals("")) {
               
                button5.setText(kitchen.XandOGenerator());
                if (button5.getText().equals("X")) {
                    topLabel.setText("Turn: O");

                } else {
                    topLabel.setText("Turn: X");
                }
                  count++;

            }

            String b1 = button1.getText();
            String b2 = button2.getText();
            String b3 = button3.getText();
            String b4 = button4.getText();
            String b5 = button5.getText();
            String b6 = button6.getText();
            String b7 = button7.getText();
            String b8 = button8.getText();
            String b9 = button9.getText();
            boolean hasWon = (!b1.equals("") && b1.equals(b2) && b2.equals(b3)
                    || (!b1.equals("") && b1.equals(b4) && b4.equals(b7))
                    || (!b1.equals("") && b1.equals(b5) && b5.equals(b9))
                    || (!b3.equals("") && b3.equals(b5) && b5.equals(b7))
                    || (!b3.equals("") && b3.equals(b6) && b6.equals(b9))
                    || (!b2.equals("") && b2.equals(b5) && b5.equals(b8))
                    || (!b4.equals("") && b4.equals(b5) && b5.equals(b6))
                    || (!b7.equals("") && b7.equals(b8) && b8.equals(b9))) ;

            if(hasWon || count>= 9){
                topLabel.setText("The end!");
                button1.setDisable(true);
                button2.setDisable(true);
                button3.setDisable(true);
                button4.setDisable(true);
                button5.setDisable(true);
                button6.setDisable(true);
                button7.setDisable(true);

                button8.setDisable(true);
                button9.setDisable(true);
            }
        });

        button6.setOnAction(e -> {
            if (button6.getText().equals("")) {
               
                button6.setText(kitchen.XandOGenerator());
                if (button6.getText().equals("X")) {
                    topLabel.setText("Turn: O");
                } else {
                    topLabel.setText("Turn: X");
                }
                  count++;

            }

            String b1 = button1.getText();
            String b2 = button2.getText();
            String b3 = button3.getText();
            String b4 = button4.getText();
            String b5 = button5.getText();
            String b6 = button6.getText();
            String b7 = button7.getText();
            String b8 = button8.getText();
            String b9 = button9.getText();
            boolean hasWon = (!b1.equals("") && b1.equals(b2) && b2.equals(b3)
                    || (!b1.equals("") && b1.equals(b4) && b4.equals(b7))
                    || (!b1.equals("") && b1.equals(b5) && b5.equals(b9))
                    || (!b3.equals("") && b3.equals(b5) && b5.equals(b7))
                    || (!b3.equals("") && b3.equals(b6) && b6.equals(b9))
                    || (!b2.equals("") && b2.equals(b5) && b5.equals(b8))
                    || (!b4.equals("") && b4.equals(b5) && b5.equals(b6))
                    || (!b7.equals("") && b7.equals(b8) && b8.equals(b9))) ;

            if(hasWon || count>= 9){
                topLabel.setText("The end!");
                button1.setDisable(true);
                button2.setDisable(true);
                button3.setDisable(true);
                button4.setDisable(true);
                button5.setDisable(true);
                button6.setDisable(true);
                button7.setDisable(true);

                button8.setDisable(true);
                button9.setDisable(true);
            }
        });
        button7.setOnAction(e -> {
            if (button7.getText().equals("")) {
                
                button7.setText(kitchen.XandOGenerator());
                if (button7.getText().equals("X")) {
                    topLabel.setText("Turn: O");
                } else {
                    topLabel.setText("Turn: X");
                }
                  count++;

            }

            String b1 = button1.getText();
            String b2 = button2.getText();
            String b3 = button3.getText();
            String b4 = button4.getText();
            String b5 = button5.getText();
            String b6 = button6.getText();
            String b7 = button7.getText();
            String b8 = button8.getText();
            String b9 = button9.getText();
            boolean hasWon = (!b1.equals("") && b1.equals(b2) && b2.equals(b3)
                    || (!b1.equals("") && b1.equals(b4) && b4.equals(b7))
                    || (!b1.equals("") && b1.equals(b5) && b5.equals(b9))
                    || (!b3.equals("") && b3.equals(b5) && b5.equals(b7))
                    || (!b3.equals("") && b3.equals(b6) && b6.equals(b9))
                    || (!b2.equals("") && b2.equals(b5) && b5.equals(b8))
                    || (!b4.equals("") && b4.equals(b5) && b5.equals(b6))
                    || (!b7.equals("") && b7.equals(b8) && b8.equals(b9))) ;

            if(hasWon || count>= 9){
                topLabel.setText("The end!");
                button1.setDisable(true);
                button2.setDisable(true);
                button3.setDisable(true);
                button4.setDisable(true);
                button5.setDisable(true);
                button6.setDisable(true);
                button7.setDisable(true);

                button8.setDisable(true);
                button9.setDisable(true);
            }
        });
        button8.setOnAction(e -> {
            if (button8.getText().equals("")) {
                
                button8.setText(kitchen.XandOGenerator());
                if (button8.getText().equals("X")) {
                    topLabel.setText("Turn: O");
                } else {
                    topLabel.setText("Turn: X");
                }
                 count++;

            }

            String b1 = button1.getText();
            String b2 = button2.getText();
            String b3 = button3.getText();
            String b4 = button4.getText();
            String b5 = button5.getText();
            String b6 = button6.getText();
            String b7 = button7.getText();
            String b8 = button8.getText();
            String b9 = button9.getText();
            boolean hasWon = (!b1.equals("") && b1.equals(b2) && b2.equals(b3)
                    || (!b1.equals("") && b1.equals(b4) && b4.equals(b7))
                    || (!b1.equals("") && b1.equals(b5) && b5.equals(b9))
                    || (!b3.equals("") && b3.equals(b5) && b5.equals(b7))
                    || (!b3.equals("") && b3.equals(b6) && b6.equals(b9))
                    || (!b2.equals("") && b2.equals(b5) && b5.equals(b8))
                    || (!b4.equals("") && b4.equals(b5) && b5.equals(b6))
                    || (!b7.equals("") && b7.equals(b8) && b8.equals(b9))) ;

            if(hasWon || count>= 9){
                topLabel.setText("The end!");
                button1.setDisable(true);
                button2.setDisable(true);
                button3.setDisable(true);
                button4.setDisable(true);
                button5.setDisable(true);
                button6.setDisable(true);
                button7.setDisable(true);

                button8.setDisable(true);
                button9.setDisable(true);
            }
        });
        button9.setOnAction(e -> {
            if (button9.getText().equals("")) {
                
                button9.setText(kitchen.XandOGenerator());
                if (button9.getText().equals("X")) {
                    topLabel.setText("Turn: O");
                } else {
                    topLabel.setText("Turn: X");
                }
                count++;

            }

            String b1 = button1.getText();
            String b2 = button2.getText();
            String b3 = button3.getText();
            String b4 = button4.getText();
            String b5 = button5.getText();
            String b6 = button6.getText();
            String b7 = button7.getText();
            String b8 = button8.getText();
            String b9 = button9.getText();
            boolean hasWon = (!b1.equals("") && b1.equals(b2) && b2.equals(b3)
                    || (!b1.equals("") && b1.equals(b4) && b4.equals(b7))
                    || (!b1.equals("") && b1.equals(b5) && b5.equals(b9))
                    || (!b3.equals("") && b3.equals(b5) && b5.equals(b7))
                    || (!b3.equals("") && b3.equals(b6) && b6.equals(b9))
                    || (!b2.equals("") && b2.equals(b5) && b5.equals(b8))
                    || (!b4.equals("") && b4.equals(b5) && b5.equals(b6))
                    || (!b7.equals("") && b7.equals(b8) && b8.equals(b9))) ;

            if(hasWon || count>= 9){
                topLabel.setText("The end!");
                button1.setDisable(true);
                button2.setDisable(true);
                button3.setDisable(true);
                button4.setDisable(true);
                button5.setDisable(true);
                button6.setDisable(true);
                button7.setDisable(true);

                button8.setDisable(true);
                button9.setDisable(true);
            }

            
        });
        borderLayout.setTop(topLabel);
        borderLayout.setCenter(layout);
        return borderLayout;

    }

    public void onAction() {

    }
}
