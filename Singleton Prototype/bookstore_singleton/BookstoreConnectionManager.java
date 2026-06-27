public class BookstoreConnectionManager {
    private static BookstoreConnectionManager instance;

    private boolean connectionStatus;
    private String databaseURL;
    private String username;
    private String password;
    private int activeConnectionCount;

    private BookstoreConnectionManager() {
        connectionStatus = false;
        databaseURL = "jdbc:mysql://localhost:3306/online_bookstore";
        username = "admin";
        password = "12345";
        activeConnectionCount = 0;
    }

    public static BookstoreConnectionManager getInstance() {
        if (instance == null) {
            instance = new BookstoreConnectionManager();
        }
        return instance;
    }

    public void connect() {
        if (!connectionStatus) {
            connectionStatus = true;
            System.out.println("Database connected: " + databaseURL);
        }
        activeConnectionCount++;
    }

    public void disconnect() {
        if (activeConnectionCount > 0) {
            activeConnectionCount--;
        }

        if (activeConnectionCount == 0) {
            connectionStatus = false;
            System.out.println("Database disconnected.");
        }
    }

    public void executeQuery(String query) {
        if (!connectionStatus) {
            System.out.println("Please connect to the database first.");
            return;
        }
        System.out.println("Executing: " + query);
    }

    public void beginTransaction() {
        if (connectionStatus) {
            System.out.println("Transaction started by " + username + ".");
        }
    }

    public void closeConnection() {
        connectionStatus = false;
        activeConnectionCount = 0;
        System.out.println("All database connections closed.");
    }

    public void showConnectionInfo() {
        System.out.println("Connected: " + connectionStatus);
        System.out.println("Active connection count: " + activeConnectionCount);
    }
}
