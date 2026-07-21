package adapter;

public class AdapterTest {

    public static void main(String[] args) {

        PaymentProcessor payPal = new PaypalAdapter();
        payPal.processPayment(2500);

        PaymentProcessor razorpay = new RazorpayAdapter();
        razorpay.processPayment(5000);

    }

}