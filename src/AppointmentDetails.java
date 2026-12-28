public final class AppointmentDetails {
    private final String date;
    private final String time;
    private final String room;

    public AppointmentDetails(String date, String time, String room) {
        if (!Person.hasText(date) || !Person.hasText(time) || !Person.hasText(room)) {
            throw new IllegalArgumentException("Date, time and room are required");
        }
        this.date = date.strip();
        this.time = time.strip();
        this.room = room.strip();
    }

    @Override
    public String toString() {
        return date + " at " + time + " | room " + room;
    }
}
