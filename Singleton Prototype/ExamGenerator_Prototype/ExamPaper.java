import java.util.ArrayList;
import java.util.List;

public abstract class ExamPaper implements Cloneable {
    protected String title;
    protected String instructions;
    protected List<String> questionList;
    protected String departmentName;
    protected String examDate;
    protected String marksDistribution;

    protected ExamPaper(String title, String instructions, String departmentName, String examDate, String marksDistribution) {
        this.title = title;
        this.instructions = instructions;
        this.departmentName = departmentName;
        this.examDate = examDate;
        this.marksDistribution = marksDistribution;
        this.questionList = new ArrayList<>();
    }

    @Override
    public ExamPaper clone() {
        try {
            ExamPaper copy = (ExamPaper) super.clone();
            copy.questionList = new ArrayList<>(this.questionList);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Exam paper could not be cloned", e);
        }
    }

    public void addQuestion(String question) {
        questionList.add(question);
    }

    public void removeQuestion(String question) {
        questionList.remove(question);
    }

    public void displayPaper() {
        System.out.println("Title: " + title);
        System.out.println("Department: " + departmentName);
        System.out.println("Date: " + examDate);
        System.out.println("Marks: " + marksDistribution);
        System.out.println("Instructions: " + instructions);
        System.out.println("Questions:");
        for (int i = 0; i < questionList.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + questionList.get(i));
        }
    }

    public void setExamDate(String examDate) {
        this.examDate = examDate;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
