public class ExamGenerator {
    private final ExamPaper theoryTemplate;
    private final ExamPaper labTemplate;

    public ExamGenerator(ExamPaper theoryTemplate, ExamPaper labTemplate) {
        this.theoryTemplate = theoryTemplate;
        this.labTemplate = labTemplate;
    }

    public ExamPaper generateSectionA() {
        ExamPaper paper = theoryTemplate.clone();
        paper.setTitle("Section A - Theory");
        paper.setExamDate("2026-05-20");
        paper.addQuestion("Define the Prototype design pattern.");
        paper.addQuestion("Explain the difference between deep copy and shallow copy.");
        return paper;
    }

    public ExamPaper generateSectionB() {
        ExamPaper paper = theoryTemplate.clone();
        paper.setTitle("Section B - Theory");
        paper.setExamDate("2026-05-21");
        paper.addQuestion("Provide a real-world use case for Prototype.");
        paper.addQuestion("Write two advantages and two disadvantages of Prototype.");
        return paper;
    }

    public ExamPaper generateRetakeExam() {
        ExamPaper paper = labTemplate.clone();
        paper.setTitle("Retake - Lab");
        paper.setExamDate("2026-06-05");
        paper.addQuestion("Implement cloning in Java.");
        paper.addQuestion("Customize a cloned exam paper for a new section.");
        return paper;
    }
}
