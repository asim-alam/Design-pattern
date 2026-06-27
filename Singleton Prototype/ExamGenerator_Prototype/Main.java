public class Main {
    public static void main(String[] args) {
        ExamPaper theoryTemplate = new TheoryExamPaper(
            "Final Exam",
            "Answer all questions. No phones.",
            "Computer Science",
            "2026-05-20",
            "Section A: 50, Section B: 50"
        );
        theoryTemplate.addQuestion("Write short notes on object creation patterns.");

        ExamPaper labTemplate = new LabExamPaper(
            "Final Lab Exam",
            "Complete all tasks. Save your work.",
            "Computer Science",
            "2026-05-20",
            "Task 1: 40, Task 2: 60"
        );
        labTemplate.addQuestion("Set up the Java project and submit the source code.");

        ExamGenerator generator = new ExamGenerator(theoryTemplate, labTemplate);

        ExamPaper sectionA = generator.generateSectionA();
        ExamPaper sectionB = generator.generateSectionB();
        ExamPaper retake = generator.generateRetakeExam();

        sectionA.displayPaper();
        System.out.println();
        sectionB.displayPaper();
        System.out.println();
        retake.displayPaper();
    }
}
