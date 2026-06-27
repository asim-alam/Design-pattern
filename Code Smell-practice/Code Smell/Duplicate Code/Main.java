public class Main {
    public static void main(String[] args) {
        Item[] items = {
            new Item("Notebook", 5.50),
            new Item("Pen", 1.25),
            new Item("Stapler", 8.75)
        };

        Order order = new Order(items);

        InvoiceService invoiceService = new InvoiceService();
        invoiceService.printInvoice(order);

        ReceiptService receiptService = new ReceiptService();
        receiptService.printReceipt(order);
    }
}
