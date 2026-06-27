import java.util.List;

/**
 * MCQ family = MCQQuestion + MCQRenderer + MCQEvaluator + MCQFactory.
 * (Grouped in one file so a whole product family is easy to read at a glance.)
 */
class MCQQuestion implements Question {
    private final String text;
    private final List<String> options;
    private final int correctIndex;   // 0-based index of the right option
    private final int points;
    private final String difficulty;

    public MCQQuestion(String text, List<String> options, int correctIndex,
                       int points, String difficulty) {
        this.text = text;
        this.options = options;
        this.correctIndex = correctIndex;
        this.points = points;
        this.difficulty = difficulty;
    }

    @Override public String getType()       { return "MCQ"; }
    @Override public String getText()        { return text; }
    @Override public int getPoints()         { return points; }
    @Override public String getDifficulty()  { return difficulty; }

    public List<String> getOptions()         { return options; }
    public int getCorrectIndex()             { return correctIndex; }
}

/** Renders the prompt and its lettered options. */
class MCQRenderer implements QuestionRenderer {
    @Override
    public void render(Question q) {
        MCQQuestion m = (MCQQuestion) q;
        System.out.println("[MCQ] " + m.getText());
        List<String> opts = m.getOptions();
        for (int i = 0; i < opts.size(); i++) {
            System.out.println("   " + (char) ('A' + i) + ") " + opts.get(i));
        }
    }
}

/** Grades an answer given as a letter ("A","B"...) or the option text. */
class MCQEvaluator implements QuestionEvaluator {
    @Override
    public int evaluate(Question q, String answer) {
        MCQQuestion m = (MCQQuestion) q;
        if (answer == null || answer.isBlank()) return 0;
        String a = answer.trim();
        int chosen = -1;
        if (a.length() == 1 && Character.isLetter(a.charAt(0))) {
            chosen = Character.toUpperCase(a.charAt(0)) - 'A';
        } else {
            chosen = m.getOptions().indexOf(a);
        }
        return chosen == m.getCorrectIndex() ? m.getPoints() : 0;
    }
}

/** Abstract-factory member for the MCQ family. Source is injected (PART D). */
class MCQFactory implements QuestionFactory {
    private final QuestionSource source;

    public MCQFactory(QuestionSource source) { this.source = source; }

    @Override public Question createQuestion()        { return source.getQuestion("MCQ"); }
    @Override public QuestionRenderer createRenderer() { return new MCQRenderer(); }
    @Override public QuestionEvaluator createEvaluator() { return new MCQEvaluator(); }
}
