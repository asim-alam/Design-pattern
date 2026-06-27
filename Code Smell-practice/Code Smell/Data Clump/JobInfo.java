public class JobInfo {
    private final String department;
    private final int salary;

    public JobInfo(String department, int salary) {
        this.department = department;
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public int getSalary() {
        return salary;
    }
}
