public class Main {
    public static void main(String[] args) {
        Customer customer = new Customer("Ava", "123 Main St", "555-0100");
        Product product = new Product("Notebook", 3, 5.50, 0.1);
        ShippingDetails shipping = new ShippingDetails("Standard");
        PaymentDetails payment = new PaymentDetails("Card");

        OrderProcessor processor = new OrderProcessor();
        processor.processOrder(customer, product, shipping, payment);
    }
}
