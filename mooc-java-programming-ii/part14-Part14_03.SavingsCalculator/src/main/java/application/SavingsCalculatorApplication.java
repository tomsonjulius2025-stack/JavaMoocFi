//package application;
//
//import java.util.ArrayList;
//import javafx.application.Application;
//import javafx.stage.Stage;
//import javafx.scene.layout.BorderPane;
//import javafx.scene.chart.NumberAxis;
//import javafx.scene.chart.LineChart;
//import javafx.scene.layout.VBox;
//import javafx.scene.control.Slider;
//import javafx.scene.control.Label;
//import javafx.scene.Scene;
//import javafx.scene.chart.XYChart;
//
//public class SavingsCalculatorApplication extends Application {
//
//    public void start(Stage window) {
//        BorderPane overallLayout = new BorderPane();
//
//        NumberAxis xAxis = new NumberAxis(0, 30, 1);
//        NumberAxis yAxis = new NumberAxis(0, 125000, 2500);
//
//        LineChart<Number, Number> wholeChart = new LineChart<>(xAxis, yAxis);
//        wholeChart.setTitle("Savings calculator");
//        wholeChart.setAnimated(false);
//        xAxis.setAnimated(false);
//        
//        XYChart.Series<Number, Number> graphSeries = new XYChart.Series<>();
//
//        XYChart.Series<Number, Number> interestSeries = new XYChart.Series<>();
//        //vbox
//        VBox vboxComponent = new VBox();
//
//        BorderPane borderPaneTop = new BorderPane();
//        BorderPane borderPaneBottom = new BorderPane();
//
//        Slider sliderTop = new Slider(25, 250, 25);
//        Slider sliderBottom = new Slider(0, 10, 0);
//
//        Label labelTop = new Label("Monthly savings");
//        Label labelBottom = new Label("Yearly interest rate");
//
//        Label labelTopRight = new Label("25");
//        Label labelBottomRight = new Label("0");
//
//        
//
//        sliderTop.valueProperty().addListener((observable, oldValue, newValue) -> {
//            labelTopRight.setText("" + newValue.doubleValue());
//            double topRightValue = Double.valueOf(labelTopRight.getText());
//            double bottomRightValue = Double.valueOf(labelBottomRight.getText());
//            updateChartData(topRightValue, bottomRightValue, graphSeries, interestSeries);
//            
//        });
//        sliderBottom.valueProperty().addListener((observable, oldValue, newValue) -> {
//            labelBottomRight.setText("" + newValue.doubleValue());
//            double topRightValue = Double.valueOf(labelTopRight.getText());
//            double bottomRightValue = Double.valueOf(labelBottomRight.getText());
//            updateChartData(topRightValue, bottomRightValue, graphSeries, interestSeries);
//            
//        });
//        
//
//        wholeChart.getData().add(graphSeries);
//        wholeChart.getData().add(interestSeries);
//        
//        borderPaneTop.setLeft(labelTop);
//        borderPaneTop.setCenter(sliderTop);
//        borderPaneTop.setRight(labelTopRight);
//
//        updateChartData(25,0,graphSeries,interestSeries);
//        borderPaneBottom.setLeft(labelBottom);
//        borderPaneBottom.setCenter(sliderBottom);
//        borderPaneBottom.setRight(labelBottomRight);
//
//        vboxComponent.getChildren().add(borderPaneTop);
//        vboxComponent.getChildren().add(borderPaneBottom);
//
//        //adding the linechart to the middle of the overall layout;
//        overallLayout.setCenter(wholeChart);
//        overallLayout.setTop(vboxComponent);
//
//        //scene
//        Scene scene = new Scene(overallLayout, 600, 480);
//        window.setScene(scene);
//        window.show();
//    }
//
//    public static void main(String[] args) {
//        System.out.println("Hello world!");
//        Application.launch(SavingsCalculatorApplication.class);
//    }
//    
//    public void updateChartData(double monthlySaving, double interestRate, XYChart.Series<Number, Number> graphSeries, XYChart.Series<Number, Number> interestSeries){
//        graphSeries.getData().clear();
//        interestSeries.getData().clear();
//        
//        
//        //they say make temporaty lists to temporarily populate points instead of mutating th chart live
//        ArrayList<XYChart.Data<Number, Number>> savingsData = new ArrayList<>();
//        ArrayList<XYChart.Data<Number, Number>> interestData = new ArrayList<>();
//        double plainBalance= 0;
//        double compoundBalance = 0;
//        double annualSavings = monthlySaving*12;
//        for (int i = 0; i < 31; i++){
////            double amount =  monthlySaving*12* i;
//            if (i == 0){
//                savingsData.add(new XYChart.Data<>(i,plainBalance));
//                interestData.add(new XYChart.Data<>(i, compoundBalance));
//                continue;
//            }
//            
//            plainBalance+=annualSavings;
//            savingsData.add(new XYChart.Data<>(i,plainBalance));
//            
//            compoundBalance+= annualSavings;
//            compoundBalance = compoundBalance*(1 + (interestRate/100.0));
//            interestData.add(new XYChart.Data(i,compoundBalance));
//
//
//
////            savingBalance += annualSavings;
////            
////            double amount = (savingBalance) * Math.pow((1+(interestRate/100.0)),(1));
////            double interest = amount - savingBalance;
////            graphSeries.getData().add(new XYChart.Data(i, amount));
////            interestSeries.getData().add(new XYChart.Data(i, interest));
////            
//        
//        }
//        
//        //they say that push the full bundle data array all at once to prevent index out of bound
//        graphSeries.getData().addAll(savingsData);
//        interestSeries.getData().addAll(interestData);
//    }
//
//}


package application;
 
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
 
public class SavingsCalculatorApplication extends Application {
 
    @Override
    public void start(Stage ikkuna) {
        BorderPane display = new BorderPane();
 
        Slider monthlySum = new Slider();
        monthlySum.setMin(25);
        monthlySum.setMax(250);
        monthlySum.setSnapToTicks(true);
        monthlySum.setBlockIncrement(500);
        monthlySum.setShowTickLabels(true);
        monthlySum.setShowTickMarks(true);
 
        Slider interestRate = new Slider();
        interestRate.setMin(0);
        interestRate.setMax(10);
        interestRate.setMinorTickCount(10);
        interestRate.setShowTickLabels(true);
        interestRate.setShowTickMarks(true);
 
        Label savingsText = new Label("25");
        Label interestRateText = new Label("0");
 
        BorderPane monthlySumDisplay = new BorderPane();
        monthlySumDisplay.setLeft(new Label("Monthly savings"));
        monthlySumDisplay.setCenter(monthlySum);
        monthlySumDisplay.setRight(savingsText);
        monthlySumDisplay.setPadding(new Insets(10));
 
        BorderPane interestRateDisplay = new BorderPane();
        interestRateDisplay.setLeft(new Label("Yearly interest rate"));
        interestRateDisplay.setCenter(interestRate);
        interestRateDisplay.setRight(interestRateText);
        interestRateDisplay.setPadding(new Insets(10));
 
        VBox sliderDisplay = new VBox();
        sliderDisplay.getChildren().add(monthlySumDisplay);
        sliderDisplay.getChildren().add(interestRateDisplay);
 
        sliderDisplay.setPadding(new Insets(10));
        sliderDisplay.setSpacing(10);
 
        display.setTop(sliderDisplay);
 
        NumberAxis xAxis = new NumberAxis(0, 30, 1);
        NumberAxis yAxis = new NumberAxis();
 
        LineChart<Number, Number> savingsLineChart = new LineChart<>(xAxis, yAxis);
        savingsLineChart.setAnimated(false);
        savingsLineChart.setLegendVisible(false);
        savingsLineChart.setTitle("Savings calculator");
 
        display.setCenter(savingsLineChart);
 
        XYChart.Series savings = new XYChart.Series();
        XYChart.Series savingsWithInterest = new XYChart.Series();
 
        savingsLineChart.getData().add(savings);
        savingsLineChart.getData().add(savingsWithInterest);
 
        monthlySum.setOnMouseReleased(e -> {
            savingsText.setText("" + monthlySum.getValue());
            updateChart(monthlySum.getValue(), interestRate.getValue(), savings, savingsWithInterest);
        });
 
        interestRate.setOnMouseReleased(e -> {
 
            String interestString = "" + interestRate.getValue();
            if (interestString.length() > 4) {
                interestString = interestString.substring(0, 4);
            }
            interestRateText.setText(interestString);
            updateChart(monthlySum.getValue(), interestRate.getValue(), savings, savingsWithInterest);
        });
 
        Scene view = new Scene(display, 640, 480);
        ikkuna.setScene(view);
        ikkuna.show();
    }
 
    private void updateChart(double monthlySavings, double interestRate, XYChart.Series savings, XYChart.Series savingsWithInterest) {
        savings.getData().clear();
        savingsWithInterest.getData().clear();
 
        savings.getData().add(new XYChart.Data(0, 0));
        savingsWithInterest.getData().add(new XYChart.Data(0, 0));
 
        double previous = 0;
 
        for (int i = 1; i <= 30; i++) {
            savings.getData().add(new XYChart.Data(i, i * monthlySavings * 12));
 
            previous += monthlySavings * 12;
            previous *= (1 + interestRate / 100.0);
 
            savingsWithInterest.getData().add(new XYChart.Data(i, previous));
        }
    }
 
    public static void main(String[] args) {
        launch(SavingsCalculatorApplication.class);
        System.out.println("Hello world!");
    }
 
}