package application;

import java.util.Map;
import java.util.HashMap;

public class Logic {

    public Logic() {}

    public Map<Integer, Double> getNoInterestSavings(int numberOfYears, 
            double savingsAmount) {
        Map<Integer, Double> savingsOverTime = new HashMap<>();
        double totalSavings = 0.0;

        for (int year = 0; year <= numberOfYears; year++) {
            savingsOverTime.put(year, totalSavings);
            totalSavings += savingsAmount * 12;
        }
        return savingsOverTime;
    }

    public Map<Integer, Double> getSavingsWithInterest(int numberOfYears, 
                                                        double savingsAmount, 
                                                        double annualInterestRate) 
    {
        Map<Integer, Double> savingsOverTime = new HashMap<>();
        double totalSavings = 0.0;

        for (int year = 0; year <= numberOfYears; year++) {
            savingsOverTime.put(year, totalSavings);
            totalSavings += savingsAmount * 12;

            totalSavings *= (1 + annualInterestRate / 100);
        }
        
        return savingsOverTime;
    }
}
