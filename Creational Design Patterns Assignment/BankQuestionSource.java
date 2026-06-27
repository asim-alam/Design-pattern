import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Supporting source option - "Question Bank Mode".
 *
 * Selects predefined questions out of a {@link QuestionBank}. We walk through
 * each type's list in order (round-robin) so repeated calls hand back different
 * items and the demo output is reproducible. Swap the counter for a
 * {@code java.util.Random} index to get true pseudo-random picks.
 */
public class BankQuestionSource implements QuestionSource {

    private final QuestionBank bank = new QuestionBank();
    private final Map<String, Integer> cursor = new HashMap<>();

    @Override
    public Question getQuestion(String type) {
        List<Question> pool = bank.getByType(type);
        if (pool.isEmpty()) {
            throw new IllegalArgumentException("No bank questions for type: " + type);
        }
        int i = cursor.getOrDefault(type, 0);
        cursor.put(type, i + 1);
        return pool.get(i % pool.size());
    }

    @Override
    public String getName() {
        return "Question Bank Mode";
    }
}
