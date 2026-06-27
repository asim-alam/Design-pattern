public class TeacherModule {
    public void updateAttendance(String courseCode, String studentId) {
        AttendanceLogger logger = AttendanceLogger.getInstance();
        logger.logActivity("Teacher", "Updated attendance for " + studentId + " in " + courseCode);
    }

    public void approveRequest(String studentId) {
        AttendanceLogger logger = AttendanceLogger.getInstance();
        logger.logActivity("Teacher", "Approved attendance correction request for " + studentId);
    }
}
