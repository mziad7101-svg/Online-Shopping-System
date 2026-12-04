package Payment;

public class CreditCardPayment implements Payment {
    private String cardNumber;
    private static final int CARD_NUMBER_LENGTH = 16;

    public CreditCardPayment(String cardNumber) {
        if (cardNumber == null) {
            throw new IllegalArgumentException("Card Number cannot be null.");
        }
        if (!cardNumber.matches("[0-9]{" + CARD_NUMBER_LENGTH + "}")) {
            throw new IllegalArgumentException("Invalid card number.");
        }
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean processPayment(double price) {
        if (cardNumber.length() != CARD_NUMBER_LENGTH) {
            return false;
        } else
            return true;
    }
}

