import java.util.ArrayList;
import java.util.List;

public class LabReportTemplate extends MedicalReport {
    private List<String> testResults;

    public LabReportTemplate(String hospitalHeader, String doctorName, String reportDate) {
        super(hospitalHeader, doctorName, reportDate);
        testResults = new ArrayList<>();
    }

    @Override
    public LabReportTemplate clone() {
        LabReportTemplate copy = (LabReportTemplate) super.clone();
        copy.testResults = new ArrayList<>(testResults);
        return copy;
    }

    public void addObservation(String result) {
        testResults.add(result);
    }

    @Override
    protected void generateReport() {
        System.out.println("Lab Observations:");
        for (String result : testResults) {
            System.out.println("- " + result);
        }
    }
}
