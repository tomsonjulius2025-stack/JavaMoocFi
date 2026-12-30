package application;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.LineChart;
import java.util.Scanner;
import java.nio.file.Paths;
import javafx.scene.chart.XYChart;
import javafx.scene.Scene;

public class PartiesApplication extends Application {

    public void start(Stage window) {
        NumberAxis xAxis = new NumberAxis(1968, 2008, 10);
        NumberAxis yAxis = new NumberAxis(0, 30, 6);

        xAxis.setLabel("");
        yAxis.setLabel("");

        LineChart<Number, Number> lineChart = new LineChart<>(xAxis, yAxis);
        lineChart.setTitle("Relative support of the parties");

        try ( Scanner scanner = new Scanner(Paths.get("partiesdata.tsv"))) {
            //reading the firstLine ;
            String line1 = scanner.nextLine();
            String[] line1Array = line1.split("\t");

            while (scanner.hasNextLine()) {
                String line2 = scanner.nextLine();
                String[] line2Array = line2.split("\t");

                XYChart.Series line2Series = new XYChart.Series();
                line2Series.setName(line2Array[0]);
                for (int i = 1; i < line2Array.length; i++) {
                    if (!line2Array[i].equals("-")) {
                        line2Series.getData().add(new XYChart.Data(Integer.valueOf(line1Array[i]), Double.valueOf(line2Array[i])));
                    }
                }
                lineChart.getData().add(line2Series);
            }
        } catch (Exception e) {

        }

        Scene scene = new Scene(lineChart, 600, 480);
        window.setScene(scene);
        window.show();

    }

    public static void main(String[] args) {
        System.out.println("Hello world!");
        Application.launch(PartiesApplication.class);
    }

}
