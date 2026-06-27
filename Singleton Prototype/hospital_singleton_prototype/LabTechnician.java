public class LabTechnician {
    public LabReportTemplate createBloodTestReport(LabReportTemplate template, String patientName) {
        HospitalDatabaseManager db = HospitalDatabaseManager.getInstance();
        HospitalLogger logger = HospitalLogger.getInstance();

        LabReportTemplate report = template.clone();
        report.setPatientDetails(patientName, "Blood test review", "2026-05-23");
        report.addObservation("Hemoglobin: Normal");
        report.addObservation("White blood cell count: Slightly high");

        db.connect("Lab Technician");
        db.updatePatientRecord(patientName, "Blood test report uploaded");
        logger.logActivity("Lab report generated for " + patientName);
        db.closeConnection();

        return report;
    }
}
