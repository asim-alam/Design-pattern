public class PaymentProcessor {
    public PaymentMethod getPaymentMethod(String type) {
        if (type.equalsIgnoreCase("credit_card")) {
            return new CreditCardPayment();
        } else if (type.equalsIgnoreCase("paypal")) {
            return new PaypalPayment();
        } else {
            throw new IllegalArgumentException("Unknown payment type: " + type);
        }
    }
}
