public class Main {
    public static void main(String[] args) {
       
        OrderManager orderManager = new OrderManager();
      
        Order order = new Order("ORD-101");
        order.addItem(new Item("Refactoring Book", 45.99));
        order.addItem(new Item("Mechanical Keyboard", 120.50));

        System.out.println("--- Starting Order Processing ---");
        orderManager.createOrder(order);
        orderManager.calculateInvoice(order);
        orderManager.processPayment(order);
        orderManager.shipOrder(order);
        orderManager.sendConfirmationEmail(order);
        System.out.println("--- Order Processing Complete ---");
    }
}
