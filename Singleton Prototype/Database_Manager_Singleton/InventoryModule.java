public class InventoryModule {
    public void updateStock() {
        DatabaseConnectionManager db = DatabaseConnectionManager.getInstance();
        db.connect();
        db.executeQuery("UPDATE books SET stock = stock - 1 WHERE id = 10");
        db.disconnect();
    }

    public void checkAvailability() {
        DatabaseConnectionManager db = DatabaseConnectionManager.getInstance();
        db.connect();
        db.executeQuery("SELECT stock FROM books WHERE id = 10");
        db.disconnect();
    }
}
