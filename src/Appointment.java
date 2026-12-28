public class Appointment {
    private final Patient patient;
    private final Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        if (patient == null || doctor == null) {
            throw new IllegalArgumentException("Both people are required");
        }
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room);
    }

    public void displayInfo() {
        System.out.println("Appointment: " + details);
        patient.displayInfo();
        doctor.displayInfo();
    }
}
