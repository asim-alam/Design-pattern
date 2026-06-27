/** Concrete product + creator for the "Final Exam" format. */
public class FinalExam implements Exam {

    @Override
    public String getType() {
        return "Final Exam";
    }

    @Override
    public void displayInfo() {
        System.out.println("Final Exam    -> maximum security, definitive high-stakes weights.");
    }
}

/** Concrete Creator: decides to build a FinalExam. */
class FinalExamFactory extends ExamFactory {

    @Override
    protected Exam createExam() {
        return new FinalExam();
    }
}
