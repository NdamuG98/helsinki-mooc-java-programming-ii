package application;

import javafx.application.Application;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.XYChart;
import javafx.scene.chart.NumberAxis;
import javafx.stage.Stage;
import javafx.scene.Scene;

import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


public class PartiesApplication extends Application {
    private Map<String, Map<Integer, Double>> partyData = new HashMap<>();
    
    public void readFileContents() {
        
        
        try (Scanner reader = new Scanner(Paths.get("partiesdata.tsv"))) {
            
            String[] headers = reader.nextLine().split("\t");
            
            while (reader.hasNextLine()) {
                String[] row = reader.nextLine().split("\t");
                String category = row[0];

                Map<Integer, Double> valuesByYear = new HashMap<>();

                for (int i = 1; i < row.length; i++) {

                    String rawValue = row[i].trim();

                    try {
                        double value = Double.parseDouble(rawValue);
                        int year = Integer.parseInt(headers[i]);
                        valuesByYear.put(year, value);
                    } catch (NumberFormatException e) {
                    }
                }

                partyData.put(category, valuesByYear);
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    @Override
    public void start(Stage stage) {
        this.readFileContents();
        
        NumberAxis xAxis = new NumberAxis(1967,2008,10);
        NumberAxis yAxis = new NumberAxis();
        
        LineChart<Number, Number> lineChart = new LineChart(xAxis, yAxis);
        
        this.partyData.keySet().stream().forEach(party -> {
            XYChart.Series data = new XYChart.Series();
            data.setName(party);
            
            this.partyData.get(party).entrySet().stream().forEach(pair -> {
                data.getData().add(new XYChart.Data(pair.getKey(),
                        pair.getValue()));
            });
            lineChart.getData().add(data);
        });
        
        Scene view = new Scene(lineChart, 640, 400);
        stage.setScene(view);
        stage.show();
    }

    public static void main(String[] args) {
        launch(PartiesApplication.class);
    }

}
