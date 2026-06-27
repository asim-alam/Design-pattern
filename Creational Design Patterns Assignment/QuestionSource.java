/**
 * PART D - Question Sourcing (Inversion of Control / Strategy).
 *
 * Concrete question factories depend on THIS interface, not on a concrete
 * source. We can therefore swap "where questions come from" (a curated bank vs
 * a synthetic faker) without touching any factory - the source is injected
 * through the factory's constructor.
 *
 * Note on the signature: the assignment skeleton shows {@code getQuestion()}
 * with no argument. We pass the question {@code type} so that ONE shared source
 * instance can serve all four factories (MCQ/True-False/Essay/Programming), as
 * the Main workflow requires ("creates different factories using the selected
 * source"). This is the single, deliberate refinement to the skeleton.
 */
public interface QuestionSource {

    /** Supplies a ready-to-use question of the requested type. */
    Question getQuestion(String type);

    /** Friendly label for the dashboard, e.g. "Question Bank Mode". */
    String getName();
}
