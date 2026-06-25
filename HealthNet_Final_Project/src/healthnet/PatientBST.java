package healthnet;

class PatientBST {
    private static class Node {
        Patient patient;
        Node left, right;
        Node(Patient patient) { this.patient = patient; }
    }

    private Node root;

    public void insert(Patient patient) {
        root = insertRec(root, patient);
    }

    private Node insertRec(Node root, Patient patient) {
        if (root == null) return new Node(patient);
        if (patient.id < root.patient.id) root.left = insertRec(root.left, patient);
        else if (patient.id > root.patient.id) root.right = insertRec(root.right, patient);
        else root.patient = patient;
        return root;
    }

    public Patient search(int id) {
        Node current = root;
        while (current != null) {
            if (id == current.patient.id) return current.patient;
            current = id < current.patient.id ? current.left : current.right;
        }
        return null;
    }
}
