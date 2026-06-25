package healthnet;

public class Doctor {
    int id;
    String name;
    String specialization;
    boolean available;

    public Doctor(int id, String name, String specialization, boolean available) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.available = available;
    }

    public void display() {
        System.out.println("ID: " + id + " | Dr. " + name + " | " + specialization +
                " | Available: " + (available ? "Yes" : "No"));
    }
}
