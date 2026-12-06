package service;


import Payment.Payment;
import model.Order;

public class CheckoutService {
    public boolean processCheckout(Order order, Payment payment) {
        boolean paymentSuccessful = order.processPayment(payment);
        if (paymentSuccessful) {
            order.getCustomer().addOrderToHistory(order);
            order.getCustomer().getCart().clearCart();
        }
        return paymentSuccessful;
    }
}