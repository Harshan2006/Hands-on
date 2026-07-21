package adapter;

public class PaypalAdapter implements PaymentProcessor {

    private PayPalGateway payPalGateway;

    public PaypalAdapter() {
        payPalGateway = new PayPalGateway();
    }

    @Override
    public void processPayment(double amount) {
        payPalGateway.makePayment(amount);
    }

}