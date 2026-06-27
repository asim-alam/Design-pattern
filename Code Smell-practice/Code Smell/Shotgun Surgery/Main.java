import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Item> items = Arrays.asList(new Item("Notebook"), new Item("Pen"));
        Order order = new Order("Ava", items);

        order.validateOrder();
        order.processPayment();
        order.shipOrder();
    }
}
