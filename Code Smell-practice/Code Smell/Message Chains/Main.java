public class Main {
    public static void main(String[] args) {
        Address address = new Address("90210");
        Customer customer = new Customer(address);
        Order order = new Order(customer);

        String zip = order.getCustomerZipCode();
        System.out.println("Zip: " + zip);
    }
}
