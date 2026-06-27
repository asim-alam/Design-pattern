public class OrderProcessor {
    private final PaymentMethod paymentMethod;
    private final ShippingMethod shippingMethod;
    private final NotificationService notificationService;
    private final CalculateTotal calculator;
    private final Discount discountManager;

    // Dependency Injection: All dependencies are passed in from the outside
    public OrderProcessor(
        PaymentMethod paymentMethod, 
        ShippingMethod shippingMethod, 
        NotificationService notificationService,
        CalculateTotal calculator,
        Discount discountManager
    ) {
        this.paymentMethod = paymentMethod;
        this.shippingMethod = shippingMethod;
        this.notificationService = notificationService;
        this.calculator = calculator;
        this.discountManager = discountManager;
    }

    public double processOrder(String[][] order) {
        double total = calculator.calculateTotal(order);
        total = discountManager.discount(total);
        
        paymentMethod.process();
        shippingMethod.calculateShipping();
        notificationService.send();
        
        return total;
    }
}
