public class Main {
    public static void main(String[] args) {
        Order order = new Order("ORD-12345");
        order.addItem(new Item("Laptop", 1200.00));
        order.addItem(new Item("Mouse", 25.50));
        order.addItem(new Item("Keyboard", 75.00));

        InvoiceGenerator generator = new InvoiceGenerator();
        generator.generateInvoice(order);
    }
}
