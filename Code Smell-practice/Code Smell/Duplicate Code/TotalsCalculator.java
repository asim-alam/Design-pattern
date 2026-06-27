public class TotalsCalculator {
    public static double calculateTotalWithTax(Order order, double taxRate) {
        double total = 0;
        for (Item item : order.getItems()) {
            total += item.getPrice();
        }
        double tax = total * taxRate;
        return total + tax;
    }
}
