public class Main {
    public static void main(String[] args) {

        PaymentProcessor paymentProcessor = new PaymentProcessor();
        ShippingProcessor shippingProcessor = new ShippingProcessor();
        NotificationProcessor notificationProcessor = new NotificationProcessor();

        PaymentMethod payment = paymentProcessor.getPaymentMethod("credit_card");
        ShippingMethod shipping = shippingProcessor.getShippingMethod("express");
        NotificationService notification = notificationProcessor.getNotificationService("email");
        
        CalculateTotal calculator = new CalculateTotal();
        Discount discount = new Discount();

        OrderProcessor processor = new OrderProcessor(
            payment, 
            shipping, 
            notification, 
            calculator, 
            discount
        );

        
        String[][] order = {
            {"Laptop Bag", "45.50"},
            {"Mouse", "25.00"},
            {"Keyboard", "60.00"}
        };

        double finalTotal = processor.processOrder(order);
        System.out.println("Final total: $" + finalTotal);
    }
}
