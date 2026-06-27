/** Programming family = Question + Renderer + Evaluator + Factory. */
class ProgrammingQuestion implements Question {
    private final String text;
    private final String language;
    private final String expectedOutput;   // what a correct program should print
    private final int points;
    private final String difficulty;

    public ProgrammingQuestion(String text, String language, String expectedOutput,
                               int points, String difficulty) {
        this.text = text;
        this.language = language;
        this.expectedOutput = expectedOutput;
        this.points = points;
        this.difficulty = difficulty;
    }

    @Override public String getType()      { return "Programming"; }
    @Override public String getText()       { return text; }
    @Override public int getPoints()        { return points; }
    @Override public String getDifficulty() { return difficulty; }

    public String getLanguage()             { return language; }
    public String getExpectedOutput()       { return expectedOutput; }
}

class ProgrammingRenderer implements QuestionRenderer {
    @Override
    public void render(Question q) {
        ProgrammingQuestion p = (ProgrammingQuestion) q;
        System.out.println("[Programming - " + p.getLanguage() + "] " + p.getText());
        System.out.println("   (your program must output: \"" + p.getExpectedOutput() + "\")");
    }
}

/** Grades by comparing the produced output against the expected output. */
class ProgrammingEvaluator implements QuestionEvaluator {
    @Override
    public int evaluate(Question q, String answer) {
        ProgrammingQuestion p = (ProgrammingQuestion) q;
        if (answer == null) return 0;
        return answer.trim().equalsIgnoreCase(p.getExpectedOutput().trim())
                ? p.getPoints() : 0;
    }
}

class ProgrammingFactory implements QuestionFactory {
    private final QuestionSource source;

    public ProgrammingFactory(QuestionSource source) { this.source = source; }

    @Override public Question createQuestion()        { return source.getQuestion("Programming"); }
    @Override public QuestionRenderer createRenderer() { return new ProgrammingRenderer(); }
    @Override public QuestionEvaluator createEvaluator() { return new ProgrammingEvaluator(); }
}
