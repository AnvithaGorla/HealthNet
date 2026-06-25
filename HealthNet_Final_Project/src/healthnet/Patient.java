package healthnet;

public class Patient {
    int id;
    String name;
    int age;
    String disease;
    int severity;

    public Patient(int id, String name, int age, String disease, int severity) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
        this.severity = severity;
    }

    public String toFileString() {
        return id + "," + name + "," + age + "," + disease + "," + severity;
    }

    public void display() {
        System.out.println("ID: " + id + " | Name: " + name + " | Age: " + age +
                " | Disease: " + disease + " | Severity: " + severity);
    }
}
