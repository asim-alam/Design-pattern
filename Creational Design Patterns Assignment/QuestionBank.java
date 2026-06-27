import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A pre-populated, in-memory "repository" of curated questions, grouped by type.
 * BankQuestionSource pulls items out of here. In a real LMS this would be a
 * database table; here it is a simple Map for clarity.
 */
public class QuestionBank {

    private final Map<String, List<Question>> store = new HashMap<>();

    public QuestionBank() {
        // ----- MCQ items (all worth 2 marks, varying difficulty) -----
        add(new MCQQuestion(
                "Which keyword is used to inherit a class in Java?",
                Arrays.asList("implements", "extends", "inherits", "super"),
                1, 2, "Medium"));
        add(new MCQQuestion(
                "Which of these is NOT a primitive type in Java?",
                Arrays.asList("int", "boolean", "String", "double"),
                2, 2, "Easy"));

        // ----- True/False items -----
        add(new TrueFalseQuestion(
                "A Java interface can contain default methods.",
                true, 1, "Easy"));

        // ----- Essay items -----
        add(new EssayQuestion(
                "Explain the Open/Closed Principle with an example.",
                Arrays.asList("open", "closed", "extension", "modification"),
                40, 10, "Hard"));

        // ----- Programming items -----
        add(new ProgrammingQuestion(
                "Write a program that prints the sum of 2 and 3.",
                "Java", "5", 20, "Hard"));
    }

    private void add(Question q) {
        store.computeIfAbsent(q.getType(), k -> new ArrayList<>()).add(q);
    }

    /** @return all curated questions of the given type (never null). */
    public List<Question> getByType(String type) {
        return store.getOrDefault(type, new ArrayList<>());
    }
}
