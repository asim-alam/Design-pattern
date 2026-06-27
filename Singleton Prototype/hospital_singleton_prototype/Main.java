public class Main {
    public static void main(String[] args) {
        Receptionist receptionist = new Receptionist();
        Doctor doctor = new Doctor();
        LabTechnician labTechnician = new LabTechnician();

        PrescriptionTemplate prescriptionTemplate = new PrescriptionTemplate(
            "City Care Hospital",
            "Dr. Ayesha Rahman",
            "2026-05-23"
        );

        LabReportTemplate labTemplate = new LabReportTemplate(
            "City Care Hospital",
            "Dr. Ayesha Rahman",
            "2026-05-23"
        );

        receptionist.registerPatient("Tanvir Hasan");

        MedicalReport prescription = doctor.createPrescription(prescriptionTemplate, "Tanvir Hasan");
        MedicalReport labReport = labTechnician.createBloodTestReport(labTemplate, "Tanvir Hasan");

        System.out.println();
        prescription.printReport();

        System.out.println();
        labReport.printReport();
    }
}
