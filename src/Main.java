import java.util.Locale;
import java.util.Scanner;

public class Main {
    private static Person find(Person[] people, int id) {
        for (Person person : people) {
            if (person.getId() == id) return person;
        }
        return null;
    }

    private static void showPeople(Person[] people) {
        for (Person person : people) person.displayInfo();
    }

    // Consume one line per prompt so bad input cannot spill into the next command.
    private static String read(Scanner in, String prompt) {
        System.out.print(prompt);
        return in.hasNextLine() ? in.nextLine().strip() : "";
    }

    private static int readInt(Scanner in, String prompt) {
        try (Scanner line = new Scanner(read(in, prompt))) {
            if (!line.hasNextInt()) return -1;
            int value = line.nextInt();
            return line.hasNext() ? -1 : value;
        }
    }

    private static double readAmount(Scanner in) {
        try (Scanner line = new Scanner(read(in, "Amount in KZT: "))) {
            line.useLocale(Locale.US);
            if (!line.hasNextDouble()) return Double.NaN;
            double value = line.nextDouble();
            return line.hasNext() ? Double.NaN : value;
        }
    }

    private static void edit(Scanner in, Person[] people, int choice) {
        Person person = find(people, readInt(in, "Person ID: "));
        if (person == null) {
            System.out.println("Unknown ID.");
        } else if (choice == 5) {
            person.displayInfo();
        } else if (choice == 8) {
            if (!(person instanceof Doctor)) {
                System.out.println("Doctor ID required.");
                return;
            }
            Doctor doctor = (Doctor) person;
            String text = read(in, "New specialization: ");
            doctor.setSpecialization(text);
            System.out.println(doctor.getSpecialization().equals(text)
                    ? "Specialization updated." : "Specialization cannot be blank.");
        } else if (person instanceof Patient) {
            Patient patient = (Patient) person;
            Billable account = patient;
            double amount = readAmount(in);
            boolean ok = choice == 6 ? account.addCharge(amount) : account.payBill(amount);
            System.out.println(ok ? "Transaction successful." : "Transaction rejected. Check amount and balance.");
            System.out.println("Balance: " + patient.getOutstandingBalance() + " KZT");
        } else {
            System.out.println("Patient ID required.");
        }
    }

    public static void main(String[] args) {
        Patient first = new Patient("Amina Sadyk", 32, "Migraine", 5000);
        Patient second = new Patient("Arman Beken", 49, "Asthma", 8000);
        Patient third = new Patient();
        third.setName("Dana Askar");
        third.setAge(27);
        third.setDiagnosis("Anemia");
        Doctor one = new Doctor("Ali Nurin", 44, "Neurology", 680000);
        Doctor two = new Doctor("Sara Omir", 38, "Pulmonology", 620000);
        Doctor three = new Doctor();
        three.setName("Emil Bek");
        three.setAge(41);
        three.setSpecialization("Hematology");
        three.setSalary(650000);

        Patient[] patients = {first, second, third};
        Doctor[] doctors = {one, two, three};
        Person[] people = {first, second, third, one, two, three};
        Department[] departments = {
            new Department("Neurosciences", new Doctor[]{one}),
            new Department("Internal Medicine", new Doctor[]{two, three})
        };
        Appointment[] visits = {
            new Appointment(first, one, "2027-01-04", "09:00", "201"),
            new Appointment(second, two, "2027-01-04", "10:30", "104"),
            new Appointment(third, three, "2027-01-05", "11:00", "106")
        };

        System.out.println("Hospital directory");
        showPeople(people);
        System.out.println("First appointment before the change:");
        visits[0].displayInfo();
        one.setSpecialization("Clinical Neurology");
        System.out.println("Same appointment after the change:");
        visits[0].displayInfo();

        try (Scanner in = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n1 Patients | 2 Doctors | 3 Departments | 4 Appointments");
                System.out.println("5 Find by ID | 6 Charge | 7 Pay | 8 Change specialization | 0 Exit");
                System.out.print("Choice: ");
                if (!in.hasNextLine()) return;
                int option = readInt(in, "");
                switch (option) {
                    case 0:
                        System.out.println("Goodbye.");
                        return;
                    case 1: showPeople(patients); break;
                    case 2: showPeople(doctors); break;
                    case 3:
                        for (Department department : departments) department.displayInfo();
                        break;
                    case 4:
                        for (Appointment visit : visits) visit.displayInfo();
                        break;
                    case 5: case 6: case 7: case 8:
                        edit(in, people, option);
                        break;
                    default: System.out.println("Invalid menu option.");
                }
            }
        }
    }
}

