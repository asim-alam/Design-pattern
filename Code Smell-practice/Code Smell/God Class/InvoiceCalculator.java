public class InvoiceCalculator {
    public void calculateInvoice(Order order) {
        double total = 0;
        for (Item item : order.getItems()) {
            total += item.getPrice();
        }
        System.out.println("Total for Order " + order.getId() + ": $" + total);
    }
}
