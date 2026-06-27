// Scenario:
// The `OrderManager` class is responsible for too many tasks — from order creation to shipping, 
// payment processing, and email notification. If a bug occurs in the `createOrder()` method, 
// there’s a risk that it might inadvertently affect other methods like `processPayment()` or `shipOrder()`. 
// As the system grows, maintaining and testing this class will become increasingly difficult.
//
// Task for Students:
// Refactor the `OrderManager` class by extracting responsibility into separate classes 
// (e.g., `PaymentProcessor`, `ShippingService`, `EmailService`, etc.).
// Apply the Extract Class refactoring technique.

import java.util.ArrayList;
import java.util.List;

public class OrderManager {
    private List<Order> orders = new ArrayList<>();
    private PaymentProcessor paymentProcessor = new PaymentProcessor();
    private ShippingService shippingService = new ShippingService();
    private EmailService emailService = new EmailService();
    private InvoiceCalculator invoiceCalculator = new InvoiceCalculator();

    public void createOrder(Order order) {
        orders.add(order);
        System.out.println("Order " + order.getId() + " created.");
    }

    public void processPayment(Order order) {
        paymentProcessor.processPayment(order);
    }

    public void shipOrder(Order order) {
        shippingService.shipOrder(order);
    }

    public void sendConfirmationEmail(Order order) {
        emailService.sendConfirmationEmail(order);
    }

    public void calculateInvoice(Order order) {
        invoiceCalculator.calculateInvoice(order);
    }
}
