public class Main {
    public static void main(String[] args) {
        CustomerModule customerModule = new CustomerModule();
        OrderModule orderModule = new OrderModule();
        InventoryModule inventoryModule = new InventoryModule();
        PaymentModule paymentModule = new PaymentModule();

        customerModule.createCustomer();
        customerModule.searchCustomer();

        orderModule.createOrder();
        orderModule.updateOrderStatus();

        inventoryModule.checkAvailability();
        inventoryModule.updateStock();

        paymentModule.processPayment();
        paymentModule.refundPayment();

        DatabaseConnectionManager db = DatabaseConnectionManager.getInstance();
        db.showStatus();
    }
}
