public class PaymentModule {
    public void processPayment() {
        DatabaseConnectionManager db = DatabaseConnectionManager.getInstance();
        db.connect();
        db.beginTransaction();
        db.executeQuery("INSERT INTO payments(order_id, amount) VALUES(1, 1250)");
        db.disconnect();
    }

    public void refundPayment() {
        DatabaseConnectionManager db = DatabaseConnectionManager.getInstance();
        db.connect();
        db.executeQuery("UPDATE payments SET status = 'Refunded' WHERE order_id = 1");
        db.disconnect();
    }
}
