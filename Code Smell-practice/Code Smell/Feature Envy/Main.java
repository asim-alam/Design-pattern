public class Main {
    public static void main(String[] args) {
        LineItem[] items = {
            new LineItem("Notebook", 5.50),
            new LineItem("Pen", 1.25),
            new LineItem("Stapler", 8.75)
        };

        Invoice invoice = new Invoice(items, 0.2);

        InvoicePrinter printer = new InvoicePrinter();
        printer.printInvoice(invoice);
    }
}
