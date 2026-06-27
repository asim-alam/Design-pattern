public class BookPaymentModule {
    public void processPayment() {
        BookstoreConnectionManager db = BookstoreConnectionManager.getInstance();
        db.connect();
        db.executeQuery("INSERT INTO payments VALUES(501, 101, 850)");
        db.disconnect();
    }
}
