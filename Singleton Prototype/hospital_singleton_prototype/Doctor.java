public class Doctor {
    public PrescriptionTemplate createPrescription(PrescriptionTemplate template, String patientName) {
        HospitalDatabaseManager db = HospitalDatabaseManager.getInstance();
        HospitalLogger logger = HospitalLogger.getInstance();

        PrescriptionTemplate prescription = template.clone();
        prescription.setPatientDetails(patientName, "Seasonal fever", "2026-05-23");
        prescription.addMedicine("Napa 500mg");
        prescription.addMedicine("Vitamin C");

        db.connect("Doctor");
        db.updatePatientRecord(patientName, "Prescription created");
        logger.logActivity("Doctor created prescription for " + patientName);
        db.closeConnection();

        return prescription;
    }
}
