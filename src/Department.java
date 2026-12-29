public class Department {
    private String name;
    private final Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        if (name != null && !name.isBlank()) this.name = name;
        this.doctors = (doctors == null) ? new Doctor[0] : doctors;
    }

    public void displayInfo() {
        System.out.println("Department: " + name);
        for (Doctor doctor : doctors) {
            if (doctor != null) {
                System.out.println("  " + doctor.shortLabel() + " -> " + doctor);
            }
        }
    }
}