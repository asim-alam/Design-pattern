public class HospitalLogger {
    private static HospitalLogger instance;

    private HospitalLogger() {
    }

    public static HospitalLogger getInstance() {
        if (instance == null) {
            instance = new HospitalLogger();
        }
        return instance;
    }

    public void logActivity(String message) {
        System.out.println("[LOG] " + message);
    }
}
