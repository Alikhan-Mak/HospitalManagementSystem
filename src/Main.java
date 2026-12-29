import java.util.Locale;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
    private static Patient[] patients;
    private static Doctor[] doctors;
    private static Department[] departments;
    private static Appointment[] appointments;

    public static void main(String[] args) {
        createData();
        demonstrate();
        runMenu();
    }

    private static void createData() {
        Patient p1 = new Patient("Aruzhan Sadykova", 20, "Flu", 5000);
        Patient p2 = new Patient("Daniyar Omarov", 34, "Fracture", 12000);
        Patient p3 = new Patient();
        p3.setName("Madina Ali");
        p3.setAge(45);
        p3.setDiagnosis("Migraine");

        Doctor d1 = new Doctor("Askar Nurlanov", 50, "Cardiology", 600000);
        Doctor d2 = new Doctor("Dana Kim", 39, "Surgery", 550000);
        Doctor d3 = new Doctor();
        d3.setName("Timur Bekov");
        d3.setAge(41);
        d3.setSpecialization("Therapy");
        d3.setSalary(450000);

        patients = new Patient[]{p1, p2, p3};
        doctors = new Doctor[]{d1, d2, d3};
        departments = new Department[]{
                new Department("Cardiology Department", new Doctor[]{d1}),
                new Department("General Medicine", new Doctor[]{d2, d3})
        };
        appointments = new Appointment[]{
                new Appointment(p1, d1, "2027-01-11", "09:00", "101"),
                new Appointment(p2, d2, "2027-01-12", "11:30", "205"),
                new Appointment(p3, d3, "2027-01-13", "15:00", "310")
        };
    }

    private static void demonstrate() {
        System.out.println("=== Overriding through a Person reference ===");
        Person[] people = {patients[0], patients[1], patients[2],
                doctors[0], doctors[1], doctors[2]};
        for (Person person : people) person.displayInfo();

        System.out.println("=== Invalid constructor input ===");
        Doctor invalid = new Doctor("", 500, " ", -1);
        invalid.displayInfo();

        System.out.println("=== Specialization before and after ===");
        appointments[0].displayInfo();
        doctors[0].setSpecialization("Cardiac Surgery");
        appointments[0].displayInfo();
    }

    private static void runMenu() {
        while (true) {
            System.out.println("\n1 Patients  2 Doctors  3 Departments  4 Appointments");
            System.out.println("5 Find person  6 Add charge  7 Pay bill");
            System.out.println("8 Update specialization  0 Exit");
            Integer choice = readInt("Choice: ");
            if (choice == null) {
                if (!scanner.hasNextLine()) return;
                System.out.println("Error: enter a number.");
                continue;
            }
            switch (choice) {
                case 1 -> { for (Patient p : patients) p.displayInfo(); }
                case 2 -> { for (Doctor d : doctors) d.displayInfo(); }
                case 3 -> { for (Department d : departments) d.displayInfo(); }
                case 4 -> { for (Appointment a : appointments) a.displayInfo(); }
                case 5 -> findPerson();
                case 6 -> changeBalance(true);
                case 7 -> changeBalance(false);
                case 8 -> updateSpecialization();
                case 0 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Error: unknown option.");
            }
        }
    }

    private static void findPerson() {
        Integer id = readInt("Person ID: ");
        if (id != null) {
            for (Patient p : patients) {
                if (p.getId() == id) { p.displayInfo(); return; }
            }
            for (Doctor d : doctors) {
                if (d.getId() == id) { d.displayInfo(); return; }
            }
        }
        System.out.println("Error: person not found.");
    }

    private static void changeBalance(boolean isCharge) {
        Integer id = readInt("Patient ID: ");
        Patient patient = null;
        for (Patient p : patients) {
            if (id != null && p.getId() == id) patient = p;
        }
        if (patient == null) {
            System.out.println("Error: patient not found.");
            return;
        }
        System.out.print("Amount: ");
        if (!scanner.hasNextDouble()) {
            if (scanner.hasNextLine()) scanner.nextLine();
            System.out.println("Error: enter a number.");
            return;
        }
        double amount = scanner.nextDouble();
        scanner.nextLine();
        boolean success = isCharge ? patient.addCharge(amount) : patient.payBill(amount);
        System.out.println(success ? "Success." : "Error: operation rejected.");
        System.out.println("Balance: " + patient.getOutstandingBalance());
    }

    private static void updateSpecialization() {
        Integer id = readInt("Doctor ID: ");
        for (Doctor d : doctors) {
            if (id != null && d.getId() == id) {
                System.out.print("New specialization: ");
                String text = scanner.hasNextLine() ? scanner.nextLine() : "";
                System.out.println(d.setSpecialization(text)
                        ? "Success." : "Error: specialization cannot be blank.");
                return;
            }
        }
        System.out.println("Error: doctor not found.");
    }

    private static Integer readInt(String prompt) {
        System.out.print(prompt);
        if (scanner.hasNextInt()) {
            int value = scanner.nextInt();
            scanner.nextLine();
            return value;
        }
        if (scanner.hasNextLine()) scanner.nextLine();
        return null;
    }
}