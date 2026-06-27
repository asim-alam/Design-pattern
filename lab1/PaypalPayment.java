public class PaypalPayment implements PaymentMethod {
    @Override
    public void process() {
        System.out.println("Processing PayPal payment");
    }
}
