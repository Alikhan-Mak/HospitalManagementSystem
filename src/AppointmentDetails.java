public class AppointmentDetails {
    private String date;
    private String time;
    private String room;

    public AppointmentDetails(String date, String time, String room) {
        if (isValid(date)) this.date = date;
        if (isValid(time)) this.time = time;
        if (isValid(room)) this.room = room;
    }

    private boolean isValid(String value) {
        return value != null && !value.isBlank();
    }

    @Override
    public String toString() {
        return "Date: " + date + ", Time: " + time + ", Room: " + room;
    }
}