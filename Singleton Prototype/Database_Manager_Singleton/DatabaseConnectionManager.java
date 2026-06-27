public class DatabaseConnectionManager {
    private static DatabaseConnectionManager instance;

    private boolean connectionStatus;
    private String databaseURL;
    private String username;
    private String password;
    private int activeConnectionCount;

    private DatabaseConnectionManager() {
        connectionStatus = false;
        databaseURL = "jdbc:mysql://localhost:3306/bookstore";
        username = "book_user";
        password = "book_pass";
        activeConnectionCount = 0;
    }

    public static DatabaseConnectionManager getInstance() {
        if (instance == null) {
            instance = new DatabaseConnectionManager();
        }
        return instance;
    }

    public void connect() {
        if (!connectionStatus) {
            connectionStatus = true;
            System.out.println("Connected to " + databaseURL + " as " + username);
        }
        activeConnectionCount++;
    }

    public void disconnect() {
        if (activeConnectionCount > 0) {
            activeConnectionCount--;
        }

        if (activeConnectionCount == 0) {
            connectionStatus = false;
            System.out.println("Database connection is now closed.");
        }
    }

    public void executeQuery(String query) {
        if (!connectionStatus) {
            throw new IllegalStateException("Not connected");
        }

        System.out.println("Query executed: " + query);
    }

    public void beginTransaction() {
        if (!connectionStatus) {
            throw new IllegalStateException("Not connected");
        }

        System.out.println("Transaction started.");
    }

    public void closeConnection() {
        if (connectionStatus) {
            connectionStatus = false;
            activeConnectionCount = 0;
            System.out.println("Connection forcefully closed.");
        } else {
            System.out.println("No active connection to close.");
        }
    }

    public void showStatus() {
        System.out.println("Connection active: " + connectionStatus);
        System.out.println("Active users: " + activeConnectionCount);
    }
}
