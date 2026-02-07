package application;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.chart.XYChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.LineChart;


public class ShanghaiApplication extends Application {
    
    @Override
    public void start(Stage stage) {
        stage.setTitle("Helsinki Univesity Shanghai Rankings");
        
        // defining the chart axes
        final NumberAxis xAxis = new NumberAxis(2007, 2017, 11);
        final NumberAxis yAxis = new NumberAxis();
        xAxis.setLabel("Year");
        yAxis.setLabel("Ranking");
        
        // defining the chart
        final LineChart<Number, Number> lineChart = 
                new LineChart(xAxis, yAxis);
        
        // defining the data series
        XYChart.Series series = new XYChart.Series();
         
        // populate the series with data points
        series.getData().add(new XYChart.Data(2007, 73));
        series.getData().add(new XYChart.Data(2008, 68));
        series.getData().add(new XYChart.Data(2009, 72));
        series.getData().add(new XYChart.Data(2010, 72));
        series.getData().add(new XYChart.Data(2011, 74));
        series.getData().add(new XYChart.Data(2012, 73));
        series.getData().add(new XYChart.Data(2013, 76));
        series.getData().add(new XYChart.Data(2014, 73));
        series.getData().add(new XYChart.Data(2015, 67));
        series.getData().add(new XYChart.Data(2016, 56));
        series.getData().add(new XYChart.Data(2017, 56));
        
        Scene scene = new Scene(lineChart, 600, 400);
        lineChart.getData().add(series);         
        
        stage.setScene(scene);
        stage.show();
    }
    
    public static void main(String[] args) {
        launch(ShanghaiApplication.class);
    }

}
