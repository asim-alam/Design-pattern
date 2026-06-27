/** Concrete product + creator for the "Midterm Exam" format. */
public class MidtermExam implements Exam {

    @Override
    public String getType() {
        return "Midterm Exam";
    }

    @Override
    public void displayInfo() {
        System.out.println("Midterm Exam  -> single attempt, strict time limit, comprehensive rules.");
    }
}

/** Concrete Creator: decides to build a MidtermExam. */
class MidtermExamFactory extends ExamFactory {

    @Override
    protected Exam createExam() {
        return new MidtermExam();
    }
}
