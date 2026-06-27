public class HospitalDatabaseManager {
    private static HospitalDatabaseManager instance;

    private boolean connectionStatus;
    private String serverAddress;
    private int activeUserCount;

    private HospitalDatabaseManager() {
        connectionStatus = false;
        serverAddress = "hospital-db.local";
        activeUserCount = 0;
    }

    public static HospitalDatabaseManager getInstance() {
        if (instance == null) {
            instance = new HospitalDatabaseManager();
        }
        return instance;
    }

    public void connect(String userRole) {
        if (!connectionStatus) {
            connectionStatus = true;
            System.out.println("Connected to hospital server: " + serverAddress);
        }
        activeUserCount++;
        System.out.println(userRole + " is using the database.");
    }

    public void executeQuery(String query) {
        if (!connectionStatus) {
            System.out.println("Database is not connected.");
            return;
        }
        System.out.println("Query: " + query);
    }

    public void updatePatientRecord(String patientName, String update) {
        executeQuery("Update record for " + patientName + ": " + update);
    }

    public void closeConnection() {
        if (activeUserCount > 0) {
            activeUserCount--;
        }

        if (activeUserCount == 0) {
            connectionStatus = false;
            System.out.println("Hospital database connection closed.");
        }
    }
}
