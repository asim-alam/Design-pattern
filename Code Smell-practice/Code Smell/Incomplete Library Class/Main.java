import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Employee employee = new Employee(LocalDate.of(1995, 5, 10));
        System.out.println("Age: " + employee.getAge());
    }
}
