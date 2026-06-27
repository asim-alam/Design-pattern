/**
 * PART A - Factory Method Pattern (Creator).
 *
 * Declares the "factory method" createExam(). Subclasses decide which concrete
 * Exam to instantiate. The client picks a factory and calls createExam() without
 * ever writing `new MidtermExam()` itself - that is the whole point of the
 * pattern: creation is decoupled from use.
 *
 * Open/Closed Principle: to add a brand-new format (e.g. CertificationExam) you
 * add a new Exam + a new ExamFactory subclass. You never edit this class.
 */
public abstract class ExamFactory {

    /** The factory method - overridden by each concrete factory. */
    public abstract Exam createExam();
}
