public class Invoice {
    private final LineItem[] items;
    private final double taxRate;

    public Invoice(LineItem[] items, double taxRate) {
        this.items = items;
        this.taxRate = taxRate;
    }

    public LineItem[] getItems() {
        return items;
    }

    public double calculateSubtotal() {
        double subtotal = 0;
        for (LineItem item : items) {
            subtotal += item.getPrice();
        }
        return subtotal;
    }

    public double calculateTax() {
        return calculateSubtotal() * taxRate;
    }

    public double calculateTotal() {
        return calculateSubtotal() + calculateTax();
    }
}
