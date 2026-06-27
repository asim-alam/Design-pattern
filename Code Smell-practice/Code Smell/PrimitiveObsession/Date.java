import java.time.LocalDate;

public class Date {
    private LocalDate date = LocalDate.now();

    public Date() {}

    public Date(int year, int month, int day) {
        this.date = LocalDate.of(year, month, day);
    }

    public String getDateAsString() {
        return date.toString();
    }

    @Override
    public String toString() {
        return date.toString();
    }
}
