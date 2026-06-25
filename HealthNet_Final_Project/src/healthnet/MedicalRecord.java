package healthnet;

public class MedicalRecord {
    int patientId;
    String diagnosis;
    String treatment;
    String prescription;

    public MedicalRecord(int patientId, String diagnosis, String treatment, String prescription) {
        this.patientId = patientId;
        this.diagnosis = diagnosis;
        this.treatment = treatment;
        this.prescription = prescription;
    }

    public void display() {
        System.out.println("Patient ID: " + patientId + " | Diagnosis: " + diagnosis +
                " | Treatment: " + treatment + " | Prescription: " + prescription);
    }
}
