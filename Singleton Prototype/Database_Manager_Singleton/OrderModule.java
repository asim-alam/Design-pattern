public class OrderModule {

    public void createOrder() {
        DatabaseConnectionManager db = DatabaseConnectionManager.getInstance();
        db.connect();
        db.executeQuery("INSERT INTO orders(customer_id, total_amount) VALUES(1, 1250)");
        db.disconnect();
        System.out.println("Order created.");
    }

    public void updateOrderStatus() {
        DatabaseConnectionManager db = DatabaseConnectionManager.getInstance();
        db.connect();
        db.executeQuery("UPDATE orders SET status = 'Shipped' WHERE id = 1");
        db.disconnect();
    }
}
