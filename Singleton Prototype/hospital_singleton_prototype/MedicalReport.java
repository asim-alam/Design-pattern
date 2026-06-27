public abstract class MedicalReport implements Cloneable {
    protected String patientName;
    protected String doctorName;
    protected String diagnosis;
    protected String reportDate;
    protected String hospitalHeader;

    protected MedicalReport(String hospitalHeader, String doctorName, String reportDate) {
        this.hospitalHeader = hospitalHeader;
        this.doctorName = doctorName;
        this.reportDate = reportDate;
        this.patientName = "Not assigned";
        this.diagnosis = "Pending";
    }

    @Override
    public MedicalReport clone() {
        try {
            return (MedicalReport) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Report could not be cloned", e);
        }
    }

    public void setPatientDetails(String patientName, String diagnosis, String reportDate) {
        this.patientName = patientName;
        this.diagnosis = diagnosis;
        this.reportDate = reportDate;
    }

    public void printReport() {
        System.out.println(hospitalHeader);
        System.out.println("Patient: " + patientName);
        System.out.println("Doctor: " + doctorName);
        System.out.println("Date: " + reportDate);
        System.out.println("Diagnosis: " + diagnosis);
        generateReport();
    }

    protected abstract void generateReport();
}
