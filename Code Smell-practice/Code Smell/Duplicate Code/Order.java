public class Order {
    private final Item[] items;

    public Order(Item[] items) {
        this.items = items;
    }

    public Item[] getItems() {
        return items;
    }
}
