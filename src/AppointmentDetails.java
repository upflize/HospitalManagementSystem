public class AppointmentDetails {
    private String date;
    private String time;
    private String room;

    public AppointmentDetails(String date, String time, String room) {
        this.date = Person.hasText(date) ? date : "Not assigned";
        this.time = Person.hasText(time) ? time : "Not assigned";
        this.room = Person.hasText(room) ? room : "Not assigned";
    }

    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getRoom() { return room; }

    @Override
    public String toString() {
        return "Date: " + date + ", Time: " + time + ", Room: " + room;
    }
}
