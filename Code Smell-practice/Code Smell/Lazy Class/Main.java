public class Main {
    public static void main(String[] args) {
        logAudit("User login event");
    }

    private static void logAudit(String message) {
        System.out.println("Audit Log: " + message);
    }
}
