/**
 * Concrete product + its concrete creator for the "Practice Quiz" format.
 * Kept in one file so the product and the factory that builds it sit together.
 */
public class PracticeQuiz implements Exam {

    @Override
    public String getType() {
        return "Practice Quiz";
    }

    @Override
    public void displayInfo() {
        System.out.println("Practice Quiz  -> unlimited attempts, low stakes, casual rules.");
    }
}

/** Concrete Creator: decides to build a PracticeQuiz. */
class PracticeQuizFactory extends ExamFactory {

    @Override
    protected Exam createExam() {
        return new PracticeQuiz();
    }
}
