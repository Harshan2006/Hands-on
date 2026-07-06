package Algorithm_Data_Structure.exercise7_forecasting;

public class ForecastTest {

    public static void main(String[] args) {

        double currentValue = 100000;
        double annualGrowthRate = 0.10; // 10%
        int years = 5;

        double futureValue = FinancialForecast.forecastValue(
                currentValue,
                annualGrowthRate,
                years
        );

        System.out.println("===== Financial Forecast =====");
        System.out.println("Current Value : ₹" + currentValue);
        System.out.println("Annual Growth Rate : " + (annualGrowthRate * 100) + "%");
        System.out.println("Forecast Years : " + years);
        System.out.printf("Future Value : ₹%.2f%n", futureValue);

    }

}