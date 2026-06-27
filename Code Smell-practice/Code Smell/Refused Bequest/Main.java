public class Main {
    public static void main(String[] args) {
        Manager manager = new Manager();
        manager.setSalary(80000);
        manager.giveRaise(5000);

        Developer developer = new Developer();
        developer.setSalary(70000);
        developer.giveRaise(3000);

        System.out.println("Manager salary: " + manager.getSalary());
        System.out.println("Developer salary: " + developer.getSalary());
    }
}
