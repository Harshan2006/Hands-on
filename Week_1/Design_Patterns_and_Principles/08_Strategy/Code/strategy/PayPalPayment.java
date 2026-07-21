package strategy;

public class PayPalPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {

        System.out.println("Paid rupees " + amount + " using PayPal.");

    }

}