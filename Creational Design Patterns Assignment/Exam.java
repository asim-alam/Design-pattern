/**
 * PART A - Factory Method Pattern (Product interface).
 *
 * Every exam format (PracticeQuiz, MidtermExam, FinalExam) is a "product"
 * that the engine treats uniformly through this interface. The engine never
 * needs to know the concrete class - it only talks to Exam.
 */
public interface Exam {

    /** Human-readable exam type, e.g. "Midterm Exam". */
    String getType();

    /** Prints a short description of this exam's stakes / rules. */
    void displayInfo();
}
