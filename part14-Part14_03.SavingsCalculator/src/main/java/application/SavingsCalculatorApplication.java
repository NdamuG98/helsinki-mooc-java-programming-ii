package application;


import java.util.Map;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.control.Slider;
import javafx.scene.control.Label;

import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;




public class SavingsCalculatorApplication extends Application {
    
    
    @Override
    public void start (Stage window) {
        BorderPane mainLayout = new BorderPane();
        BorderPane monthlySavingsLayout = new BorderPane();
        BorderPane yearlyInterestRateLayout = new BorderPane();   
        
        
        // The line chart
        NumberAxis xAxis = new NumberAxis(0, 30, 1);
        NumberAxis yAxis = new NumberAxis();
        
        LineChart lineChart = new LineChart(xAxis, yAxis);
        lineChart.setTitle("Monthly Savings");
        
        // Sliders
        Slider monthlySavings  = new Slider(25, 250, 25);
        monthlySavings.setShowTickMarks(true);
        monthlySavings.setShowTickLabels(true);


        Slider yearlyInterestRate = new Slider(0, 10, 5);
        yearlyInterestRate.setShowTickMarks(true);
        yearlyInterestRate.setShowTickLabels(true);
        
        // Slider labels
        Label yearlyInterestRateValue  = new Label("");
        yearlyInterestRateValue.setText("" + 
                yearlyInterestRate.getValue());
        
        yearlyInterestRateValue.textProperty().bind(
            yearlyInterestRate.valueProperty().asString("Value: %.1f")
        );
        
        
        Label monthlySavingsValue = new Label("");
        
        monthlySavingsValue.textProperty().bind(
            monthlySavings.valueProperty().asString("Value: %.1f")
        );
        
        monthlySavingsLayout.setLeft(new Label("Monthly savings"));
        monthlySavingsLayout.setCenter(monthlySavings);
        monthlySavingsLayout.setRight(monthlySavingsValue);
        
        
        yearlyInterestRateLayout.setLeft(new Label("Yearly interest rate"));
        yearlyInterestRateLayout.setCenter(yearlyInterestRate);
        yearlyInterestRateLayout.setRight(yearlyInterestRateValue);
        
        VBox slidersLayout = new VBox();
        slidersLayout.getChildren().addAll(monthlySavingsLayout,
                yearlyInterestRateLayout);
        
        // Program logic
        Logic savingsLogic = new Logic();

        // Create the series
        XYChart.Series<Number, Number> savingsNoInterestSeries  =
                new XYChart.Series<>();
        savingsNoInterestSeries.setName("No Interest");

        XYChart.Series<Number, Number> savingsWithInterestSeries = 
                new XYChart.Series<>();
        savingsWithInterestSeries.setName("With Interest");

        // Add series to chart
        lineChart.getData().addAll(savingsNoInterestSeries
                , savingsWithInterestSeries);

        // INITIAL POPULATION OF THE LINE CHART
        double initialSavings = monthlySavings.getValue();
        double initialInterest = yearlyInterestRate.getValue();

        // No interest
        // With interest
        updateNoInterestSeries(savingsNoInterestSeries, savingsLogic, 
                initialSavings);

        // With interest
        updateInterestSeries(savingsWithInterestSeries, savingsLogic, 
                initialSavings, initialInterest);


        // Updating series based on savings slider changes
        monthlySavings.valueProperty().addListener((obs, oldVal, newVal) -> {
            updateNoInterestSeries(savingsNoInterestSeries, savingsLogic, 
                    newVal.doubleValue());


        updateInterestSeries(savingsWithInterestSeries, savingsLogic, 
                newVal.doubleValue(), yearlyInterestRate.getValue());
        });


        // Updating series based on interest slider changes
        yearlyInterestRate.valueProperty().addListener((obs, oldVal, newVal) -> {
            updateInterestSeries(
                savingsWithInterestSeries,
                savingsLogic,
                monthlySavings.getValue(),
                newVal.doubleValue()
            );
        });

        mainLayout.setTop(slidersLayout);
        mainLayout.setCenter(lineChart);
      
                
        Scene scene = new Scene(mainLayout);
        window.setScene(scene);
        window.show();
        
        
    }
    
    private void updateInterestSeries (
            XYChart.Series<Number, Number> series,
            Logic logic,
            double savingsAmount,
            double annualInterestRate
    ) {
        series.getData().clear();
        
        Map<Integer, Double> data = 
                logic.getSavingsWithInterest(30, 
                        savingsAmount, 
                        annualInterestRate);
        
        data.entrySet().forEach(entry -> {
            series.getData().add(
                    new XYChart.Data<>(entry.getKey(), entry.getValue())
            );
        });
        
    }
    
    
    private void updateNoInterestSeries (XYChart.Series<Number, Number> series,
            Logic logic,
            double savingsAmount) {

        series.getData().clear();
        
        Map<Integer, Double> data;
        data = logic.getNoInterestSavings(30, savingsAmount);
        
        data.entrySet().forEach(entry -> {
            series.getData().add(
                    new XYChart.Data<>(entry.getKey(), entry.getValue())
            );
        });        
    }

    public static void main(String[] args) {
        launch(SavingsCalculatorApplication.class);
    }

}
