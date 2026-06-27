/**
 * PART B - Abstract Factory Pattern (the "grading logic" member of the family).
 * Applies grading rules to a student answer and returns the marks awarded.
 */
public interface QuestionEvaluator {

    /** @return marks awarded for {@code answer} (0 if wrong). */
    int evaluate(Question q, String answer);
}
