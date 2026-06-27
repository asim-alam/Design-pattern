public class CustomerModule {
    public void createCustomer() {
        DatabaseConnectionManager db = DatabaseConnectionManager.getInstance();
        db.connect();
        db.executeQuery("INSERT INTO customers(name, email) VALUES('Rahim', 'rahim@example.com')");
        db.disconnect();
    }

    public void searchCustomer() {
        DatabaseConnectionManager db = DatabaseConnectionManager.getInstance();
        db.connect();
        db.executeQuery("SELECT * FROM customers WHERE name = 'Rahim'");
        db.disconnect();
    }
}
