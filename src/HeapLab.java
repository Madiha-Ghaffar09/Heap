import java.util.*;

class Patient {
    private String name;
    private int age;
    private int severity;

    public Patient(String name, int age, int severity) {
        this.name = name;
        this.age = age;
        this.severity = severity;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public int getSeverity() {
        return severity;
    }
    @Override
    public String toString() {
        return "Patient Name: " + name +
                ", Age: " + age +
                ", Severity: " + severity;
    }
}

class HospitalEmergencySystem {

    private PriorityQueue<Patient> queue;

    public HospitalEmergencySystem() {

        queue = new PriorityQueue<>((p1, p2) -> {
            if (p1.getSeverity() != p2.getSeverity()) {
                return p2.getSeverity() - p1.getSeverity();
            }
            return p2.getAge() - p1.getAge();
        });
    }

    public void addPatient(Patient p) {
        queue.add(p);
        System.out.println(p.getName() + " added successfully.");
    }

    public void treatPatient() {
        if (queue.isEmpty()) {
            System.out.println("No patients available");
        } else {
            Patient treated = queue.poll();
            System.out.println("Treating Patient:");
            System.out.println(treated);
        }
    }

    public void viewNextPatient() {
        if (queue.isEmpty()) {
            System.out.println("No patients available");
        } else {
            System.out.println("Next Patient:");
            System.out.println(queue.peek());
        }
    }

    public void displayAllPatients() {

        if (queue.isEmpty()) {
            System.out.println("No patients available");
            return;
        }

        PriorityQueue<Patient> tempQueue =
                new PriorityQueue<>(queue);

        System.out.println("\nPatients in Priority Order:");

        while (!tempQueue.isEmpty()) {
            System.out.println(tempQueue.poll());
        }
    }
}

public class HeapLab {
    public static void main(String[] args) {
        HospitalEmergencySystem hospital =
                new HospitalEmergencySystem();

        hospital.addPatient(new Patient("Ali", 45, 8));
        hospital.addPatient(new Patient("Sara", 60, 9));
        hospital.addPatient(new Patient("Ahmed", 70, 9));
        hospital.addPatient(new Patient("Hina", 30, 5));
        hospital.addPatient(new Patient("Bilal", 50, 10));

        hospital.viewNextPatient();

        hospital.displayAllPatients();

        System.out.println("\n--- Treating Patients ---");
        hospital.treatPatient();
        hospital.treatPatient();

        System.out.println("\n--- Remaining Patients ---");
        hospital.displayAllPatients();
    }
}