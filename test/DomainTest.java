public class DomainTest {
    private static void check(boolean condition, String description) {
        if (!condition) throw new AssertionError(description);
        System.out.println("PASS " + description);
    }

    public static void main(String[] args) {
        Patient p = new Patient(null, -2, " ", 5000);
        Doctor d = new Doctor(" ", 121, null, Double.NaN);
        check(p.getId() == 1 && d.getId() == 2 && new Patient().getId() == 3
                && new Doctor().getId() == 4, "Shared IDs 1, 2, 3, 4");
        check(p.getName().equals("Unknown") && p.getAge() == 0 && d.getAge() == 0
                && d.getSalary() == 0 && p.getDiagnosis().equals("Not assigned")
                && d.getSpecialization().equals("Not assigned"), "Constructor defaults");
        d.setAge(120); d.setAge(121); d.setName("Sam"); d.setName(null);
        d.setSalary(900); d.setSalary(-8); d.setSalary(Double.POSITIVE_INFINITY);
        d.setSpecialization("ENT"); d.setSpecialization(" ");
        p.setDiagnosis("Cold"); p.setDiagnosis(null);
        check(d.getAge() == 120 && d.getName().equals("Sam") && d.getSalary() == 900
                && d.getSpecialization().equals("ENT") && p.getDiagnosis().equals("Cold"),
                "Invalid setters preserve values");
        check(p.addCharge(2000) && p.getOutstandingBalance() == 7000, "Charge: 7000");
        check(p.payBill(3000) && p.getOutstandingBalance() == 4000, "Payment: 4000");
        check(!p.payBill(5000) && p.getOutstandingBalance() == 4000, "Overpayment rejected: 4000");
        for (double x : new double[]{0, -1, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY}) {
            check(!p.addCharge(x) && !p.payBill(x) && p.getOutstandingBalance() == 4000,
                    "Both operations rejected: " + x);
        }
        check(!p.addCharge(1e-99) && p.getOutstandingBalance() == 4000,
                "Charge too small to change balance rejected");
        check(!p.payBill(1e-99) && p.getOutstandingBalance() == 4000,
                "Payment too small to change balance rejected");
        Patient large = new Patient("Lee", 20, "Cold", Double.MAX_VALUE);
        check(!large.addCharge(Double.MAX_VALUE) && large.getOutstandingBalance() == Double.MAX_VALUE,
                "Overflow prevented");
        check(p.payBill(4000) && p.getOutstandingBalance() == 0, "Full payment: 0");
        check(p.addCharge(0.1) && p.addCharge(0.2) && p.getOutstandingBalance() == 0.3,
                "Decimal charges: 0.30");
        check(p.payBill(0.3) && p.getOutstandingBalance() == 0,
                "No remainder after decimal payment");
        try {
            new Appointment(p, d, "2027-01-01", "09:00", " ");
            throw new AssertionError("Blank room accepted");
        } catch (IllegalArgumentException expected) {
            System.out.println("PASS Blank room rejected");
        }
    }
}
