package healthnet;

public class Appointment {
    int patientId;
    int doctorId;
    String date;
    String time;

    public Appointment(int patientId, int doctorId, String date, String time) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
        this.time = time;
    }

    public void display() {
        System.out.println("Patient ID: " + patientId + " | Doctor ID: " + doctorId +
                " | Date: " + date + " | Time: " + time);
    }
}
