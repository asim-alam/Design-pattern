public class BookCustomerModule {
    public void createCustomer() {
        BookstoreConnectionManager db = BookstoreConnectionManager.getInstance();
        db.connect();
        db.executeQuery("INSERT INTO customers VALUES(1, 'Mina')");
        db.disconnect();
    }

    public void searchCustomer() {
        BookstoreConnectionManager db = BookstoreConnectionManager.getInstance();
        db.connect();
        db.executeQuery("SELECT * FROM customers WHERE id = 1");
        db.disconnect();
    }
}
