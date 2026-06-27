public class LabExamPaper extends ExamPaper {
    public LabExamPaper(String title, String instructions, String departmentName, String examDate, String marksDistribution) {
        super(title, instructions, departmentName, examDate, marksDistribution);
    }

    public void addPracticalTask(String task) {
        addQuestion("Practical: " + task);
    }
}
