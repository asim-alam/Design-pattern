public class SalaryManager {
    public void applyRaise(Employee employee, int raiseAmount) {
        employee.setSalary(employee.getSalary() + raiseAmount);
    }
}
