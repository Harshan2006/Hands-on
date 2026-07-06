package adapter;

public class RazorpayGateway {

    public void processTransaction(double amount) {
        System.out.println("Payment of Rs." + amount + " processed through Razorpay.");
    }

}