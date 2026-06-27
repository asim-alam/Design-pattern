public class BookOrderModule {
    public void createOrder() {
        BookstoreConnectionManager db = BookstoreConnectionManager.getInstance();
        db.connect();
        db.beginTransaction();
        db.executeQuery("INSERT INTO orders VALUES(101, 1, 'Processing')");
        db.disconnect();
    }

    public void updateOrderStatus() {
        BookstoreConnectionManager db = BookstoreConnectionManager.getInstance();
        db.connect();
        db.executeQuery("UPDATE orders SET status = 'Delivered' WHERE id = 101");
        db.disconnect();
    }
}
