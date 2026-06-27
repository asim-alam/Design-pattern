import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AttendanceLogger {
    private static AttendanceLogger instance;

    private String logFilePath;
    private String currentSessionId;
    private String logLevel;

    private AttendanceLogger() {
        logFilePath = "attendance-system.log";
        currentSessionId = "SESSION-2026-05-23";
        logLevel = "INFO";
    }

    public static AttendanceLogger getInstance() {
        if (instance == null) {
            instance = new AttendanceLogger();
        }
        return instance;
    }

    public void logActivity(String userRole, String activity) {
        String logMessage = generateTimestamp() + " [" + logLevel + "] "
            + currentSessionId + " - " + userRole + ": " + activity;
        writeToFile(logMessage);
    }

    private void writeToFile(String message) {
        System.out.println("Writing to " + logFilePath + ": " + message);
    }

    private String generateTimestamp() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return LocalDateTime.now().format(formatter);
    }
}
