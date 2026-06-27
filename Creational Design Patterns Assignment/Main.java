import java.util.ArrayList;
import java.util.List;

/**
 * Central orchestration driver. It wires together the three creational patterns:
 *   A) Factory Method   - pick the exam FORMAT
 *   B) Abstract Factory - build question FAMILIES (data + renderer + evaluator)
 *   C) Builder          - assemble the exam CONFIGURATION fluently
 *
 * To prove the Open/Closed Principle, you can change just the two "strategy"
 * lines below (examFactory and source) and nothing else needs editing.
 */
public class Main {

    private static final String LINE =
            "=====================================================================";

    public static void main(String[] args) {

        // 1) FACTORY METHOD: choose the foundational exam format.
        ExamFactory examFactory = new MidtermExamFactory();   // <- swap freely
        Exam exam = examFactory.provisionExam();

        // 2) Choose the question sourcing option used by the factories.
        QuestionSource source = new BankQuestionSource();     // or new FakerQuestionSource()

        // 3) ABSTRACT FACTORIES: built by feeding them the selected source.
        QuestionFactory mcqFactory  = new MCQFactory(source);
        QuestionFactory tfFactory   = new TrueFalseFactory(source);
        QuestionFactory essayFactory = new EssayFactory(source);
        QuestionFactory progFactory = new ProgrammingFactory(source);

        // 4) BUILDER: fluent pipeline to assemble immutable runtime parameters.
        ExamConfiguration config = new ExamBuilder()
                .setTitle("OOP Midterm Exam")
                .setDuration(60)
                .setPassingScore(50)
                .enableNegativeMarking()
                .enableQuestionShuffle()
                .disableCalculator()
                .enableAutoSubmit()
                .build();

        // 5) Create several question components (data) via the families.
        List<Question> questions = new ArrayList<>();
        questions.add(mcqFactory.createQuestion());
        questions.add(mcqFactory.createQuestion());
        questions.add(essayFactory.createQuestion());
        questions.add(progFactory.createQuestion());
        questions.add(tfFactory.createQuestion());

        // ---- Demo: render a couple of questions and grade sample answers ----
        demo(mcqFactory, essayFactory);

        // 6) Final unified dashboard.
        printDashboard(exam, config, source, questions);
    }

    /** Shows the renderer + evaluator halves of the families actually working. */
    private static void demo(QuestionFactory mcqFactory, QuestionFactory essayFactory) {
        System.out.println("---------------------- LIVE DEMO ----------------------");

        Question mcq = mcqFactory.createQuestion();
        QuestionRenderer mcqRenderer = mcqFactory.createRenderer();
        QuestionEvaluator mcqEvaluator = mcqFactory.createEvaluator();
        mcqRenderer.render(mcq);
        String answer = "B";
        System.out.println("   Student answered: " + answer
                + "  ->  scored " + mcqEvaluator.evaluate(mcq, answer)
                + "/" + mcq.getPoints() + " marks");

        Question essay = essayFactory.createQuestion();
        QuestionRenderer essayRenderer = essayFactory.createRenderer();
        QuestionEvaluator essayEvaluator = essayFactory.createEvaluator();
        essayRenderer.render(essay);
        String essayAns = "It is open for extension but closed for modification.";
        System.out.println("   Student answered: \"" + essayAns + "\"");
        System.out.println("   ->  scored " + essayEvaluator.evaluate(essay, essayAns)
                + "/" + essay.getPoints() + " marks");
        System.out.println();
    }

    /** Prints the structured summary required by section 6 of the brief. */
    private static void printDashboard(Exam exam, ExamConfiguration cfg,
                                       QuestionSource source, List<Question> questions) {
        System.out.println(LINE);
        System.out.println("                 EXAM CREATED SUCCESSFULLY");
        System.out.println(LINE);
        System.out.println();
        System.out.printf("Type:          %s%n", exam.getType());
        System.out.printf("Title:         %s%n", cfg.getTitle());
        System.out.printf("Duration:      %d minutes%n", cfg.getDuration());
        System.out.printf("Passing Score: %d Marks%n", cfg.getPassingScore());
        System.out.println();
        System.out.println("Configuration Profiles:");
        System.out.println(flag(cfg.isNegativeMarking())  + " Negative Marking Enabled");
        System.out.println(flag(cfg.isQuestionShuffle())  + " Question Shuffle Activated");
        System.out.println(flag(cfg.isCalculatorAllowed())+ " Embedded Calculator Allowed");
        System.out.println(flag(cfg.isAutoSubmit())       + " Auto-Submit On Timeout");
        System.out.println();
        System.out.println("Question Sourcing Strategy: " + source.getName());
        System.out.println();
        System.out.println("Compiled Structural Components:");
        for (Question q : questions) {
            System.out.printf("  - [Type: %s] Points: %d  Difficulty: %s%n",
                    q.getType(), q.getPoints(), q.getDifficulty());
        }
        System.out.println(LINE);
    }

    /**
     * On/off marker for the dashboard. Uses plain ASCII checkboxes so the
     * output renders identically on every console (no UTF-8 / chcp needed).
     */
    private static String flag(boolean on) {
        return on ? "[x]" : "[ ]";   // enabled / disabled
    }
}
