public class Department {
    private final String name;
    private final Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        if (!Person.hasText(name) || doctors == null) {
            throw new IllegalArgumentException("Invalid department");
        }
        this.name = name.strip();
        this.doctors = doctors.clone();
        for (Doctor doctor : this.doctors) {
            if (doctor == null) {
                throw new IllegalArgumentException("Missing doctor");
            }
        }
    }

    public void displayInfo() {
        System.out.println("Department: " + name);
        for (Doctor doctor : doctors) doctor.displayInfo();
    }
}
