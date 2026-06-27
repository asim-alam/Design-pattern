/**
 * PART C - Builder Pattern (the Builder).
 *
 * Solves "constructor bloat": instead of one constructor with 7 arguments
 * (easy to mix up the booleans), the caller sets only what it cares about
 * through readable, chainable methods. Every flag has a sensible default, so
 * unset options are simply off.
 *
 * Each setter returns {@code this}, which is what makes the fluent chaining
 * work:  new ExamBuilder().setTitle(..).setDuration(..).build();
 */
public class ExamBuilder {
    // Defaults - a plain, low-stakes exam unless the caller opts in.
    private String title = "Untitled Exam";
    private int duration = 30;
    private int passingScore = 40;
    private boolean negativeMarking = false;
    private boolean questionShuffle = false;
    private boolean autoSubmit = false;
    private boolean calculatorAllowed = false;

    public ExamBuilder setTitle(String title)        { this.title = title; return this; }
    public ExamBuilder setDuration(int minutes)      { this.duration = minutes; return this; }
    public ExamBuilder setPassingScore(int score)    { this.passingScore = score; return this; }

    public ExamBuilder enableNegativeMarking()  { this.negativeMarking = true;  return this; }
    public ExamBuilder disableNegativeMarking() { this.negativeMarking = false; return this; }

    public ExamBuilder enableQuestionShuffle()  { this.questionShuffle = true;  return this; }
    public ExamBuilder disableQuestionShuffle() { this.questionShuffle = false; return this; }

    public ExamBuilder enableAutoSubmit()       { this.autoSubmit = true;  return this; }
    public ExamBuilder disableAutoSubmit()      { this.autoSubmit = false; return this; }

    public ExamBuilder enableCalculator()       { this.calculatorAllowed = true;  return this; }
    public ExamBuilder disableCalculator()      { this.calculatorAllowed = false; return this; }

    /** Freezes the accumulated settings into an immutable configuration. */
    public ExamConfiguration build() {
        return new ExamConfiguration(title, duration, passingScore,
                negativeMarking, questionShuffle, autoSubmit, calculatorAllowed);
    }
}
