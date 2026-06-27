public class PaymentDetails {
    private String cardNumber;
    private String cardHolderName;

    public PaymentDetails(String cardNumber, String cardHolderName) {
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
    }

    public String getCardNumber() {
        return cardNumber;
    }
}
