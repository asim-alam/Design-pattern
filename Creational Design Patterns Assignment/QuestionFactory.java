/**
 * PART B - Abstract Factory.
 *
 * Creates a whole FAMILY of related objects that must work together:
 *   Question (data) + QuestionRenderer (view) + QuestionEvaluator (grading).
 *
 * Because one factory hands out all three, it is impossible to accidentally
 * pair an MCQ question with an Essay renderer - the family stays consistent.
 *
 * PART D wiring: every concrete factory receives a QuestionSource in its
 * constructor (dependency injection), so it does NOT hardcode where the
 * question content comes from. createQuestion() simply asks the injected
 * source for content of the matching type.
 */
public interface QuestionFactory {

    Question createQuestion();

    QuestionRenderer createRenderer();

    QuestionEvaluator createEvaluator();
}
