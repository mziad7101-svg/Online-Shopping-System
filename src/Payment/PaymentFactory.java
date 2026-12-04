package Payment;

public class PaymentFactory {

    public static Payment createPayment(int choice, String cardNumber) {
        switch (choice) {
            case 1:
                return new CreditCardPayment(cardNumber);
            case 2:
                return new CashOnDelivery();
            default:
                throw new IllegalArgumentException("Invalid payment choice!");

        }
    }
}