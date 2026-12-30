package application;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.Scene;


// END SOLUTION
public class VocabularyPracticeApplication extends Application{
    private Dictionary dictionary;
    
    public void init()throws Exception{
        //create the dictionary that the application uses
        this.dictionary = new Dictionary();
    }
    
    public void start(Stage window){
        //create the viws (subviews)
        PracticeView practiceView = new PracticeView(dictionary);
        InputView inputView = new InputView(dictionary);
        
        //create a higher level layout
        BorderPane layout = new BorderPane();
        
        //creatie the menu for the general layout
        HBox menu  = new HBox();
        menu.setPadding(new Insets(20,20,20,20));
        menu.setSpacing(10);
        
        //create the menu buttons
        Button enterButton = new Button("enter new Words");
        Button practiceButton = new Button("Practice");
        
        //Add the buttons to the menu
        menu.getChildren().addAll(enterButton,practiceButton);
        layout.setTop(menu);
        
        //connect the subviews with the buttons clicking menu buttons changes subviews.
        enterButton.setOnAction(e ->{
           layout.setCenter(inputView.getView()); 
        });
        practiceButton.setOnAction(e -> {
            layout.setCenter(practiceView.getView());
        });
        
        //first show the innput view
        layout.setCenter(inputView.getView());
        
        //create the main view and add the high level layout
        Scene scene = new Scene(layout,400,300);
        
        //show the application
        window.setScene(scene);
        window.show();
        
        
    }

    public static void main(String[] args) {
        Application.launch(VocabularyPracticeApplication.class);
    }
}
