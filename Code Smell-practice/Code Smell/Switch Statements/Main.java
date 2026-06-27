public class Main {
    public static void main(String[] args) {
        OrderProcessor processor = new OrderProcessor();
        processor.processOrder(new OnlineOrder());
        processor.processOrder(new OfflineOrder());
        processor.processOrder(new SpecialOrder());
    }
}
