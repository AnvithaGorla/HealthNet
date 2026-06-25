package healthnet;

import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

class HospitalSystem {
    private final ArrayList<Patient> patients = new ArrayList<>();
    private final ArrayList<Doctor> doctors = new ArrayList<>();
    private final ArrayList<Appointment> appointments = new ArrayList<>();
    private final ArrayList<MedicalRecord> medicalRecords = new ArrayList<>();
    private final PatientBST patientBST = new PatientBST();
    private final PriorityQueue<Patient> emergencyQueue = new PriorityQueue<>((a, b) -> b.severity - a.severity);
    private final HospitalGraph graph = new HospitalGraph();

    private int icuBeds = 10;
    private int ventilators = 6;
    private int oxygenCylinders = 20;

    public void loadSampleData() {
        addPatientObject(new Patient(101, "Ravi", 45, "Fever", 3));
        addPatientObject(new Patient(102, "Kiran", 60, "Heart Issue", 8));
        addPatientObject(new Patient(103, "Anjali", 35, "Fracture", 5));

        doctors.add(new Doctor(201, "Mehta", "Cardiology", true));
        doctors.add(new Doctor(202, "Srinivas", "Orthopedics", true));
        doctors.add(new Doctor(203, "Priya", "General Medicine", true));

        graph.addRoute("Home", "Clinic", 4);
        graph.addRoute("Home", "MainRoad", 2);
        graph.addRoute("MainRoad", "Emergency", 3);
        graph.addRoute("Clinic", "Emergency", 5);
        graph.addRoute("Emergency", "HealthNet", 2);
        graph.addRoute("MainRoad", "HealthNet", 8);
    }

    private void addPatientObject(Patient patient) {
        patients.add(patient);
        patientBST.insert(patient);
    }

    public void addPatient(Scanner sc) {
        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt(); sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt(); sc.nextLine();
        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();
        System.out.print("Enter Severity Level (1-10): ");
        int severity = sc.nextInt(); sc.nextLine();

        addPatientObject(new Patient(id, name, age, disease, severity));
        System.out.println("Patient added successfully.");
    }

    public void viewPatients() {
        if (patients.isEmpty()) { System.out.println("No patients found."); return; }
        for (Patient p : patients) p.display();
    }

    public void searchPatient(Scanner sc) {
        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt(); sc.nextLine();
        Patient result = patientBST.search(id);
        if (result == null) System.out.println("Patient not found.");
        else result.display();
    }

    public void addDoctor(Scanner sc) {
        System.out.print("Enter Doctor ID: ");
        int id = sc.nextInt(); sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Specialization: ");
        String spec = sc.nextLine();
        doctors.add(new Doctor(id, name, spec, true));
        System.out.println("Doctor added successfully.");
    }

    public void viewDoctors() {
        if (doctors.isEmpty()) { System.out.println("No doctors found."); return; }
        for (Doctor d : doctors) d.display();
    }

    public void bookAppointment(Scanner sc) {
        System.out.print("Enter Patient ID: ");
        int pid = sc.nextInt();
        System.out.print("Enter Doctor ID: ");
        int did = sc.nextInt(); sc.nextLine();
        System.out.print("Enter Date (DD-MM-YYYY): ");
        String date = sc.nextLine();
        System.out.print("Enter Time: ");
        String time = sc.nextLine();

        appointments.add(new Appointment(pid, did, date, time));
        System.out.println("Appointment booked successfully.");
    }

    public void viewAppointments() {
        if (appointments.isEmpty()) { System.out.println("No appointments found."); return; }
        for (Appointment a : appointments) a.display();
    }

    public void addMedicalRecord(Scanner sc) {
        System.out.print("Enter Patient ID: ");
        int pid = sc.nextInt(); sc.nextLine();
        System.out.print("Enter Diagnosis: ");
        String diagnosis = sc.nextLine();
        System.out.print("Enter Treatment: ");
        String treatment = sc.nextLine();
        System.out.print("Enter Prescription: ");
        String prescription = sc.nextLine();
        medicalRecords.add(new MedicalRecord(pid, diagnosis, treatment, prescription));
        System.out.println("Medical record added successfully.");
    }

    public void viewMedicalRecords() {
        if (medicalRecords.isEmpty()) { System.out.println("No records found."); return; }
        for (MedicalRecord r : medicalRecords) r.display();
    }

    public void allocateResource(Scanner sc) {
        System.out.println("1. ICU Bed");
        System.out.println("2. Ventilator");
        System.out.println("3. Oxygen Cylinder");
        System.out.print("Choose resource: ");
        int ch = sc.nextInt(); sc.nextLine();

        switch (ch) {
            case 1 -> { if (icuBeds > 0) { icuBeds--; System.out.println("ICU bed allocated."); } else System.out.println("No ICU beds available."); }
            case 2 -> { if (ventilators > 0) { ventilators--; System.out.println("Ventilator allocated."); } else System.out.println("No ventilators available."); }
            case 3 -> { if (oxygenCylinders > 0) { oxygenCylinders--; System.out.println("Oxygen cylinder allocated."); } else System.out.println("No oxygen cylinders available."); }
            default -> System.out.println("Invalid resource.");
        }
    }

    public void viewResources() {
        System.out.println("ICU Beds Available: " + icuBeds);
        System.out.println("Ventilators Available: " + ventilators);
        System.out.println("Oxygen Cylinders Available: " + oxygenCylinders);
    }

    public void addEmergencyPatient(Scanner sc) {
        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt(); sc.nextLine();
        Patient patient = patientBST.search(id);
        if (patient == null) System.out.println("Patient not found.");
        else { emergencyQueue.add(patient); System.out.println("Emergency patient added with priority severity " + patient.severity); }
    }

    public void treatEmergencyPatient() {
        if (emergencyQueue.isEmpty()) { System.out.println("No emergency patients waiting."); return; }
        Patient patient = emergencyQueue.poll();
        System.out.println("Treating highest priority patient:");
        patient.display();
    }

    public void sortPatientsByAge() {
        patients.sort(Comparator.comparingInt(p -> p.age));
        System.out.println("Patients sorted by age:");
        viewPatients();
    }

    public void showAmbulanceRoute(Scanner sc) {
        System.out.println("Available locations: " + graph.getLocations());
        System.out.print("Enter start location: ");
        String start = sc.nextLine();
        System.out.print("Enter destination: ");
        String end = sc.nextLine();
        graph.dijkstra(start, end);
    }

    public void budgetAllocation(Scanner sc) {
        System.out.print("Enter hospital budget: ");
        int budget = sc.nextInt(); sc.nextLine();
        int[] cost = {4, 6, 5, 3};
        int[] value = {8, 10, 7, 4};
        String[] items = {"ICU Monitor", "Ventilator", "X-Ray Upgrade", "Oxygen Kit"};
        System.out.println("Equipment Options:");
        for (int i = 0; i < items.length; i++) {
            System.out.println(items[i] + " | Cost: " + cost[i] + " | Benefit: " + value[i]);
        }
        int maxValue = Knapsack.solve(cost, value, budget);
        System.out.println("Maximum benefit under budget = " + maxValue);
    }

    public void generateReport() {
        System.out.println("\n========== HEALTHNET FINAL REPORT ==========");
        System.out.println("Total Patients: " + patients.size());
        System.out.println("Total Doctors: " + doctors.size());
        System.out.println("Total Appointments: " + appointments.size());
        System.out.println("Total Medical Records: " + medicalRecords.size());
        System.out.println("Emergency Queue Size: " + emergencyQueue.size());
        viewResources();
        System.out.println("DSA Used: BST, PriorityQueue/Heap, Sorting, Dijkstra, 0/1 Knapsack, ArrayList");
    }

    public void saveData() {
        try (FileWriter fw = new FileWriter("healthnet_report.txt")) {
            fw.write("HEALTHNET SAVED REPORT\n");
            fw.write("Patients: " + patients.size() + "\n");
            fw.write("Doctors: " + doctors.size() + "\n");
            fw.write("Appointments: " + appointments.size() + "\n");
            fw.write("Medical Records: " + medicalRecords.size() + "\n");
            fw.write("ICU Beds: " + icuBeds + "\n");
            fw.write("Ventilators: " + ventilators + "\n");
            fw.write("Oxygen Cylinders: " + oxygenCylinders + "\n\n");
            fw.write("PATIENT DETAILS\n");
            for (Patient p : patients) fw.write(p.toFileString() + "\n");
            System.out.println("Data saved to healthnet_report.txt");
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }
}
