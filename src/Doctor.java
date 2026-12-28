public class Doctor extends Person {
    private String specialization = "Not assigned";
    private double salary;

    public Doctor() {
        super();
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        setSpecialization(specialization);
        setSalary(salary);
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getSalary() {
        return salary;
    }

    public final void setSpecialization(String specialization) {
        if (hasText(specialization)) {
            this.specialization = specialization.strip();
        }
    }

    public final void setSalary(double salary) {
        if (Double.isFinite(salary) && salary >= 0) {
            this.salary = salary;
        }
    }

    @Override
    public String toString() {
        return "Doctor #" + id + " | " + getName() + " | age " + getAge()
                + " | " + specialization + " | salary " + salary + " KZT";
    }

    @Override
    public void displayInfo() {
        System.out.println(this);
    }

}
