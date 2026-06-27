public class AdminModule {
    public void generateReport(String departmentName) {
        AttendanceLogger logger = AttendanceLogger.getInstance();
        logger.logActivity("Admin", "Generated attendance report for " + departmentName);
    }

    public void recordFailedAuthentication(String username) {
        AttendanceLogger logger = AttendanceLogger.getInstance();
        logger.logActivity("Admin", "Failed authentication attempt for username " + username);
    }
}
