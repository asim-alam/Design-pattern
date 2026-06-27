public class Receptionist {
    public void registerPatient(String patientName) {
        HospitalDatabaseManager db = HospitalDatabaseManager.getInstance();
        HospitalLogger logger = HospitalLogger.getInstance();

        db.connect("Receptionist");
        db.executeQuery("Insert new patient: " + patientName);
        logger.logActivity("Patient registered: " + patientName);
        db.closeConnection();
    }
}
