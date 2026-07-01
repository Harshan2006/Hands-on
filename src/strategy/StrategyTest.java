package strategy;

public class StrategyTest {

    public static void main(String[] args) {

        PaymentContext context =
                new PaymentContext(new CreditCardPayment());

        context.processPayment(5000);

        context.setPaymentStrategy(new PayPalPayment());

        context.processPayment(2500);

    }

}   