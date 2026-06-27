public class Main {
    public static void main(String[] args) {
        Employee employee = new Employee("Alex", 50000);
        employee.giveRaise(5000);
        System.out.println("New salary: " + employee.getSalary());
    }
}
