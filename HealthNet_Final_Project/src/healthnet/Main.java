package healthnet;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HospitalSystem system = new HospitalSystem();
        system.loadSampleData();
        int choice;

        do {
            System.out.println("\n========== HEALTHNET - Intelligent Hospital Resource Management ==========");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Search Patient by ID (BST)");
            System.out.println("4. Add Doctor");
            System.out.println("5. View Doctors");
            System.out.println("6. Book Appointment");
            System.out.println("7. View Appointments");
            System.out.println("8. Add Medical Record");
            System.out.println("9. View Medical Records");
            System.out.println("10. Allocate Resource");
            System.out.println("11. View Resource Status");
            System.out.println("12. Add Emergency Patient");
            System.out.println("13. Treat Emergency Patient (PriorityQueue)");
            System.out.println("14. Sort Patients by Age");
            System.out.println("15. Ambulance Shortest Route (Dijkstra)");
            System.out.println("16. Budget Allocation (0/1 Knapsack)");
            System.out.println("17. Generate Report");
            System.out.println("18. Save Data to File");
            System.out.println("19. Exit");
            System.out.print("Enter choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Enter a valid number: ");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> system.addPatient(sc);
                case 2 -> system.viewPatients();
                case 3 -> system.searchPatient(sc);
                case 4 -> system.addDoctor(sc);
                case 5 -> system.viewDoctors();
                case 6 -> system.bookAppointment(sc);
                case 7 -> system.viewAppointments();
                case 8 -> system.addMedicalRecord(sc);
                case 9 -> system.viewMedicalRecords();
                case 10 -> system.allocateResource(sc);
                case 11 -> system.viewResources();
                case 12 -> system.addEmergencyPatient(sc);
                case 13 -> system.treatEmergencyPatient();
                case 14 -> system.sortPatientsByAge();
                case 15 -> system.showAmbulanceRoute(sc);
                case 16 -> system.budgetAllocation(sc);
                case 17 -> system.generateReport();
                case 18 -> system.saveData();
                case 19 -> System.out.println("Thank you for using HealthNet.");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 19);
        sc.close();
    }
}
