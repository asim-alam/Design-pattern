public class Main {
    public static void main(String[] args) {
        StudentModule studentModule = new StudentModule();
        TeacherModule teacherModule = new TeacherModule();
        AdminModule adminModule = new AdminModule();

        studentModule.login("CSE-101");
        studentModule.submitAttendance("CSE-101", "CSE-221");

        teacherModule.updateAttendance("CSE-221", "CSE-101");
        teacherModule.approveRequest("CSE-101");

        adminModule.generateReport("Computer Science");
        adminModule.recordFailedAuthentication("unknown_user");
    }
}
