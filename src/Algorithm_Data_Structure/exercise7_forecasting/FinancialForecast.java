package Algorithm_Data_Structure.exercise7_forecasting;

public class FinancialForecast {

    // Recursive Method
    public static double forecastValue(double currentValue, double growthRate, int years) {

        if (years == 0) {
            return currentValue;
        }

        return forecastValue(currentValue * (1 + growthRate), growthRate, years - 1);

    }

}