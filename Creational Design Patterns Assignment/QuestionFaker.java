import java.util.Arrays;
import java.util.List;
import java.util.Random;

/**
 * Procedurally generates mock academic questions at runtime (the "Faker"
 * context). Used by {@link FakerQuestionSource}. Nothing here is read from a
 * bank - every question is synthesised on the fly.
 */
public class QuestionFaker {

    private static final String[] TOPICS = {
            "polymorphism", "encapsulation", "recursion", "hash maps", "the JVM"
    };
    private static final String[] DIFFICULTIES = { "Easy", "Medium", "Hard" };

    private final Random random = new Random(7); // fixed seed -> reproducible demo

    private String topic()      { return TOPICS[random.nextInt(TOPICS.length)]; }
    private String difficulty() { return DIFFICULTIES[random.nextInt(DIFFICULTIES.length)]; }

    public Question generate(String type) {
        String t = topic();
        switch (type) {
            case "MCQ":
                return new MCQQuestion(
                        "Auto: which statement about " + t + " is correct?",
                        Arrays.asList("Option A", "Option B", "Option C", "Option D"),
                        random.nextInt(4), 2, difficulty());
            case "True/False":
                return new TrueFalseQuestion(
                        "Auto: " + t + " is a core OOP concept.",
                        random.nextBoolean(), 1, difficulty());
            case "Essay":
                List<String> kw = Arrays.asList(t, "definition", "example");
                return new EssayQuestion(
                        "Auto: discuss " + t + " in your own words.",
                        kw, 30, 10, "Hard");
            case "Programming":
                return new ProgrammingQuestion(
                        "Auto: write code that demonstrates " + t + ".",
                        "Java", "OK", 20, "Hard");
            default:
                throw new IllegalArgumentException("Faker cannot generate type: " + type);
        }
    }
}
