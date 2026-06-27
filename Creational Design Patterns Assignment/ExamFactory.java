/**
 * PART A - Factory Method Pattern (Creator).
 *
 * Defines creator-side workflow in provisionExam(), and delegates the actual
 * product creation to the factory method createExam(). Subclasses decide which
 * concrete Exam to instantiate. The client asks the creator to provision an
 * exam without ever writing `new MidtermExam()` itself.
 *
 * Open/Closed Principle: to add a brand-new format (e.g. CertificationExam) you
 * add a new Exam + a new ExamFactory subclass. You never edit this class.
 */
public abstract class ExamFactory {

    /** Creator operation: owns the workflow and calls the factory method. */
    public Exam provisionExam() {
        return createExam();
    }

    /** The factory method - overridden by each concrete factory. */
    protected abstract Exam createExam();
}
