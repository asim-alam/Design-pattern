public class ShippingProcessor {
    public ShippingMethod getShippingMethod(String type) {
        if (type.equalsIgnoreCase("express")) {
            return new ExpressShipping();
        } else if (type.equalsIgnoreCase("standard")) {
            return new StandardShipping();
        } else {
            throw new IllegalArgumentException("Unknown shipping type: " + type);
        }
    }
}
