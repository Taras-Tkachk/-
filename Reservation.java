import java.time.LocalDate;
import java.time.LocalTime;

public class Reservation {
    private final String name;
    private final int peopleCount;
    private final LocalDate date;
    private final LocalTime time;

    public Reservation(String name, int peopleCount, LocalDate date, LocalTime time) {
        this.name = name;
        this.peopleCount = peopleCount;
        this.date = date;
        this.time = time;
    }

    @Override
    public String toString() {
        return String.format("Name: %s | People: %d | Date: %s | Time: %s",
                name, peopleCount, date, time);
    }
}