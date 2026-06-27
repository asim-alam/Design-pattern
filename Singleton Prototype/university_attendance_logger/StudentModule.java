public class StudentModule {
    public void login(String studentId) {
        AttendanceLogger logger = AttendanceLogger.getInstance();
        logger.logActivity("Student", "Login attempt by student ID " + studentId);
    }

    public void submitAttendance(String studentId, String courseCode) {
        AttendanceLogger logger = AttendanceLogger.getInstance();
        logger.logActivity("Student", studentId + " submitted attendance for " + courseCode);
    }
}
