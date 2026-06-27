public class Main {
    public static void main(String[] args) {
        BookCustomerModule customerModule = new BookCustomerModule();
        BookOrderModule orderModule = new BookOrderModule();
        BookPaymentModule paymentModule = new BookPaymentModule();

        customerModule.createCustomer();
        customerModule.searchCustomer();
        orderModule.createOrder();
        orderModule.updateOrderStatus();
        paymentModule.processPayment();

        BookstoreConnectionManager db = BookstoreConnectionManager.getInstance();
        db.showConnectionInfo();
        db.closeConnection();
    }
}
