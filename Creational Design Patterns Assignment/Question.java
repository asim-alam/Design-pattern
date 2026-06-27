/**
 * PART B - Abstract Factory Pattern (a member of the product family).
 *
 * A Question is the DATA entity. The assignment skeleton only requires
 * getType(); we add getText(), getPoints() and getDifficulty() because the
 * final dashboard prints those attributes. Concrete questions (MCQ, True/False,
 * Essay, Programming) add their own extra data (options, keywords, etc.).
 */
public interface Question {

    /** e.g. "MCQ", "True/False", "Essay", "Programming". */
    String getType();

    /** The question prompt shown to the student. */
    String getText();

    /** Mark weight of the question. */
    int getPoints();

    /** "Easy" / "Medium" / "Hard". */
    String getDifficulty();
}
