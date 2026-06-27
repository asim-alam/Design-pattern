public class Main {
    public static void main(String[] args) {
        // Correctly using value objects instead of primitives
        Money salary = new Money(1000.00);
        Date hireDate = new Date(2022, 1, 1);
    
        Employee employee = new Employee("John", salary, hireDate);
        System.out.println(employee);
    }
}
