package application;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.XYChart;
import java.util.ArrayList;
import javafx.scene.Scene;

public class ShanghaiApplication extends Application{

    
    public void start(Stage window){
        //the axes
        NumberAxis xAxis = new NumberAxis(2007, 2017,10);
        xAxis.setLabel("year");
        NumberAxis yAxis = new NumberAxis(55,75,20);
        yAxis.setLabel("ranking");
        
        //line chart
        LineChart <Number, Number > lineChart = new LineChart<>(xAxis, yAxis);
        lineChart.setTitle("Universty of Helsinki, Shanngai ranking");
        
        //the series now
        XYChart.Series<Number, Number> rankingSeries = new XYChart.Series<>();
        
        ArrayList<Number> years = new ArrayList<>();
      
        
        String rank = "73 68 72 72 74 73 76 73 67 56 56";
        String [] ranking = rank.split(" ");
        int year = 2007;
        for(int i = 0; i < 11 ; i++){
            years.add(year);
            year++;
        }
        
        for(int i = 0; i < years.size(); i++){
            rankingSeries.getData().add(new XYChart.Data(years.get(i),Integer.valueOf(ranking[i]) ));
        }
        
        //add the series to the line chart
        lineChart.getData().add(rankingSeries);
        
        //set up the scene and stage
        Scene scene = new Scene(lineChart);
       window.setScene(scene);
       window.show();
        
    }
    
    public static void main(String[] args) {
        System.out.println("Hello world!");
        Application.launch(ShanghaiApplication.class);
    }

}
