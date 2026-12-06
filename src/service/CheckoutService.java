package service;


import Payment.Payment;
import model.Customer;
import model.Order;

public class CheckoutService {
    public boolean processCheckout(Order order, Payment payment, Customer customer) {
        boolean paymentSuccessful = order.processPayment(payment);
        if (paymentSuccessful) {
            customer.addOrderToHistory(order);
            customer.getCart().clearCart();
        }
        return paymentSuccessful;
    }
}
