public class TheoryExamPaper extends ExamPaper {
    public TheoryExamPaper(String title, String instructions, String departmentName, String examDate, String marksDistribution) {
        super(title, instructions, departmentName, examDate, marksDistribution);
    }

    public void addEssayQuestion(String question) {
        addQuestion("Essay: " + question);
    }
}
