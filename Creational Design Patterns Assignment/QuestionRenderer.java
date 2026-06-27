/**
 * PART B - Abstract Factory Pattern (the "view" member of the family).
 * Knows how to display one specific kind of question on the console.
 */
public interface QuestionRenderer {

    /** Formats and prints the question. */
    void render(Question q);
}
