public class PaymentProcessor {
    public void process(Order order) {
        System.out.println("Processing payment for " + order.getCustomerName() + "...");
    }
}
