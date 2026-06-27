public class Main {
    public static void main(String[] args) {
        Employee employee = new Employee();

        ContactInfo contactInfo = new ContactInfo("123 Main St", "555-0100");
        JobInfo jobInfo = new JobInfo("Engineering", 90000);

        employee.updateEmployee("Ava", contactInfo, jobInfo);

        System.out.println("Name: " + employee.getName());
        System.out.println("Address: " + employee.getContactInfo().getAddress());
        System.out.println("Phone: " + employee.getContactInfo().getPhoneNumber());
        System.out.println("Department: " + employee.getJobInfo().getDepartment());
        System.out.println("Salary: " + employee.getJobInfo().getSalary());
    }
}
