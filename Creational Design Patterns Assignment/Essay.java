import java.util.List;

/** Essay family = Question + Renderer + Evaluator + Factory. */
class EssayQuestion implements Question {
    private final String text;
    private final List<String> keywords;   // expected key points
    private final int minWords;
    private final int points;
    private final String difficulty;

    public EssayQuestion(String text, List<String> keywords, int minWords,
                         int points, String difficulty) {
        this.text = text;
        this.keywords = keywords;
        this.minWords = minWords;
        this.points = points;
        this.difficulty = difficulty;
    }

    @Override public String getType()      { return "Essay"; }
    @Override public String getText()       { return text; }
    @Override public int getPoints()        { return points; }
    @Override public String getDifficulty() { return difficulty; }

    public List<String> getKeywords()       { return keywords; }
    public int getMinWords()                { return minWords; }
}

class EssayRenderer implements QuestionRenderer {
    @Override
    public void render(Question q) {
        EssayQuestion e = (EssayQuestion) q;
        System.out.println("[Essay] " + e.getText());
        System.out.println("   (write at least " + e.getMinWords() + " words)");
    }
}

/**
 * Simple keyword-based rubric: award marks proportional to how many expected
 * key points the answer mentions. Demonstrates that grading logic differs per
 * family - an Essay is NOT graded the same way as an MCQ.
 */
class EssayEvaluator implements QuestionEvaluator {
    @Override
    public int evaluate(Question q, String answer) {
        EssayQuestion e = (EssayQuestion) q;
        if (answer == null || answer.isBlank()) return 0;
        String lower = answer.toLowerCase();
        int hits = 0;
        for (String kw : e.getKeywords()) {
            if (lower.contains(kw.toLowerCase())) hits++;
        }
        if (e.getKeywords().isEmpty()) return 0;
        // proportional marks, rounded
        return Math.round((float) hits / e.getKeywords().size() * e.getPoints());
    }
}

class EssayFactory implements QuestionFactory {
    private final QuestionSource source;

    public EssayFactory(QuestionSource source) { this.source = source; }

    @Override public Question createQuestion()        { return source.getQuestion("Essay"); }
    @Override public QuestionRenderer createRenderer() { return new EssayRenderer(); }
    @Override public QuestionEvaluator createEvaluator() { return new EssayEvaluator(); }
}
