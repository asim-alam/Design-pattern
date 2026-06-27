/**
 * PART C - Builder Pattern (the Product).
 *
 * An IMMUTABLE settings object: all fields are private + final and there are no
 * setters, so once an ExamConfiguration is built it can never be put into an
 * inconsistent state. It is created only through the package-private constructor
 * that ExamBuilder calls inside build().
 */
public class ExamConfiguration {
    private final String title;
    private final int duration;          // minutes
    private final int passingScore;      // marks
    private final boolean negativeMarking;
    private final boolean questionShuffle;
    private final boolean autoSubmit;
    private final boolean calculatorAllowed;

    /** Package-private: only ExamBuilder may construct a configuration. */
    ExamConfiguration(String title, int duration, int passingScore,
                      boolean negativeMarking, boolean questionShuffle,
                      boolean autoSubmit, boolean calculatorAllowed) {
        this.title = title;
        this.duration = duration;
        this.passingScore = passingScore;
        this.negativeMarking = negativeMarking;
        this.questionShuffle = questionShuffle;
        this.autoSubmit = autoSubmit;
        this.calculatorAllowed = calculatorAllowed;
    }

    public String getTitle()            { return title; }
    public int getDuration()            { return duration; }
    public int getPassingScore()        { return passingScore; }
    public boolean isNegativeMarking()  { return negativeMarking; }
    public boolean isQuestionShuffle()  { return questionShuffle; }
    public boolean isAutoSubmit()       { return autoSubmit; }
    public boolean isCalculatorAllowed(){ return calculatorAllowed; }
}
