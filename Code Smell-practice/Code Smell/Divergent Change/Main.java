public class Main {
    public static void main(String[] args) {
        Employee employee = new Employee("Ava", 80000, 0.2);

        SalaryManager salaryManager = new SalaryManager();
        salaryManager.applyRaise(employee, 5000);

        TaxCalculator taxCalculator = new TaxCalculator();
        double tax = taxCalculator.calculateTax(employee);

        System.out.println("Employee: " + employee.getName());
        System.out.println("Salary: " + employee.getSalary());
        System.out.println("Tax: " + tax);
    }
}
