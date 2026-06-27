import java.util.ArrayList;
import java.util.List;

public class PrescriptionTemplate extends MedicalReport {
    private List<String> medicineList;

    public PrescriptionTemplate(String hospitalHeader, String doctorName, String reportDate) {
        super(hospitalHeader, doctorName, reportDate);
        medicineList = new ArrayList<>();
    }

    @Override
    public PrescriptionTemplate clone() {
        PrescriptionTemplate copy = (PrescriptionTemplate) super.clone();
        copy.medicineList = new ArrayList<>(medicineList);
        return copy;
    }

    public void addMedicine(String medicine) {
        medicineList.add(medicine);
    }

    @Override
    protected void generateReport() {
        System.out.println("Medicines:");
        for (String medicine : medicineList) {
            System.out.println("- " + medicine);
        }
    }
}
