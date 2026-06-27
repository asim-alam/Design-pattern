import java.util.ArrayList;
import java.util.List;

// Scenario:
// This class uses comments to explain complex logic instead of writing self-explanatory code.
// Overreliance on comments may indicate unclear code structure or poor naming. When code is changed,
// comments may become outdated and misleading.
//
// Task for Students:
// Refactor the code by replacing comments with clearer method names and logic. Use Extract Method and Rename Method
// to make the code more self-documenting so that the comments become unnecessary.

class Item {
    private String name;
    private double price;

    public Item(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}

class Order {
    private String id;
    private List<Item> items;

    public Order(String id) {
        this.id = id;
        this.items = new ArrayList<>();
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public List<Item> getItems() {
        return items;
    }

    public String getId() {
        return id;
    }
}

class OrderProcessor {

    public void processOrder(Order order) {
        if (isOrderEmpty(order)) {
            System.out.println("Order is empty");
            return;
        }

        double subtotal = calculateSubtotal(order);
        double taxAmount = calculateTax(subtotal);
        printTotalWithTax(subtotal, taxAmount);
    }

    private boolean isOrderEmpty(Order order) {
        return order.getItems().isEmpty();
    }

    private double calculateSubtotal(Order order) {
        double subtotal = 0;
        for (Item item : order.getItems()) {
            subtotal += item.getPrice();
        }
        return subtotal;
    }

    private double calculateTax(double subtotal) {
        return subtotal * 0.2;
    }

    private void printTotalWithTax(double subtotal, double taxAmount) {
        System.out.println("Total with tax: " + (subtotal + taxAmount));
    }
}

public class Main {
    public static void main(String[] args) {

        Order order = new Order("ORD-101");
        order.addItem(new Item("Refactoring Book", 45.99));
        order.addItem(new Item("Mechanical Keyboard", 120.50));

        System.out.println("--- Starting Order Processing ---");
        OrderProcessor processor = new OrderProcessor();
        processor.processOrder(order);
        System.out.println("--- Order Processing Complete ---");
    }
}
