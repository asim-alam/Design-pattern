public class Main {
    public static void main(String[] args) {
        Order order = new Order();
        order.addItem(new Item("Notebook", 5.50));
        order.addItem(new Item("Pen", 1.25));

        OrderHelper helper = new OrderHelper();
        helper.applyDiscount(order, 0.1);

        System.out.println("Total: " + order.calculateTotal());
        System.out.println("Discount: " + order.getDiscount());
    }
}
