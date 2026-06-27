/** True/False family = Question + Renderer + Evaluator + Factory. */
class TrueFalseQuestion implements Question {
    private final String text;
    private final boolean correctAnswer;
    private final int points;
    private final String difficulty;

    public TrueFalseQuestion(String text, boolean correctAnswer,
                             int points, String difficulty) {
        this.text = text;
        this.correctAnswer = correctAnswer;
        this.points = points;
        this.difficulty = difficulty;
    }

    @Override public String getType()      { return "True/False"; }
    @Override public String getText()       { return text; }
    @Override public int getPoints()        { return points; }
    @Override public String getDifficulty() { return difficulty; }

    public boolean getCorrectAnswer()       { return correctAnswer; }
}

class TrueFalseRenderer implements QuestionRenderer {
    @Override
    public void render(Question q) {
        System.out.println("[True/False] " + q.getText());
        System.out.println("   (answer: true / false)");
    }
}

class TrueFalseEvaluator implements QuestionEvaluator {
    @Override
    public int evaluate(Question q, String answer) {
        TrueFalseQuestion t = (TrueFalseQuestion) q;
        if (answer == null) return 0;
        boolean given = answer.trim().equalsIgnoreCase("true");
        return given == t.getCorrectAnswer() ? t.getPoints() : 0;
    }
}

class TrueFalseFactory implements QuestionFactory {
    private final QuestionSource source;

    public TrueFalseFactory(QuestionSource source) { this.source = source; }

    @Override public Question createQuestion()        { return source.getQuestion("True/False"); }
    @Override public QuestionRenderer createRenderer() { return new TrueFalseRenderer(); }
    @Override public QuestionEvaluator createEvaluator() { return new TrueFalseEvaluator(); }
}
