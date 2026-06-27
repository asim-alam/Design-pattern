public class Main {
    public static void main(String[] args) {
        Customer customer = new Customer("Abid", "Rahman", "abid.rahman@example.com");

        System.out.println("Full name: " + customer.getFullName());
        System.out.println("Email: " + customer.getEmail());
        System.out.println("Has email: " + customer.hasEmail());
    }
}
