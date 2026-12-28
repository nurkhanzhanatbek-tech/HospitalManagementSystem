import java.math.BigDecimal;

public class Patient extends Person implements Billable {
    private String diagnosis = "Not assigned";
    private double outstandingBalance;

    public Patient() {
        super();
    }

    public Patient(String name, int age, String diagnosis, double balance) {
        super(name, age);
        setDiagnosis(diagnosis);
        if (Double.isFinite(balance) && balance >= 0) {
            outstandingBalance = balance;
        }
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    public final void setDiagnosis(String diagnosis) {
        if (hasText(diagnosis)) {
            this.diagnosis = diagnosis.strip();
        }
    }

    private boolean validAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!validAmount(amount)) {
            return false;
        }

        // Use decimal arithmetic so paying 0.30 after two charges of 0.10 and 0.20 clears the bill.
        BigDecimal balance = BigDecimal.valueOf(outstandingBalance);
        double total = balance.add(BigDecimal.valueOf(amount)).doubleValue();
        if (!Double.isFinite(total) || total <= outstandingBalance) {
            return false;
        }
        outstandingBalance = total;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!validAmount(amount) || amount > outstandingBalance) {
            return false;
        }
        BigDecimal balance = BigDecimal.valueOf(outstandingBalance);
        double remaining = balance.subtract(BigDecimal.valueOf(amount)).doubleValue();
        if (remaining >= outstandingBalance) {
            return false;
        }
        outstandingBalance = remaining;
        return true;
    }

    @Override
    public String toString() {
        return "Patient #" + id + " | " + getName() + " | age " + getAge()
                + " | " + diagnosis + " | balance " + outstandingBalance + " KZT";
    }

    @Override
    public void displayInfo() {
        System.out.println(this);
    }

}
