public class ShippingHandler {
    public void ship(Order order) {
        System.out.println("Shipping order for " + order.getCustomerName() + "...");
    }
}
