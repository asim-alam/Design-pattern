/**
 * Supporting source option - "Auto / Faker Mode".
 *
 * Generates simulated academic content dynamically instead of reading from a
 * bank. Because it implements the same {@link QuestionSource} interface, the
 * factories can use either source without changing their creation logic.
 */
public class FakerQuestionSource implements QuestionSource {

    private final QuestionFaker faker = new QuestionFaker();

    @Override
    public Question getQuestion(String type) {
        return faker.generate(type);
    }

    @Override
    public String getName() {
        return "Auto / Faker Mode";
    }
}
