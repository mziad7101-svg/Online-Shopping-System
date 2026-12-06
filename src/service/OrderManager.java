package service;

import model.Order;
import model.OrderStatus;

import java.util.LinkedHashMap;
import java.util.Queue;
import java.util.ArrayDeque;

public class OrderManager {

    private LinkedHashMap<Integer, Order> orders = new LinkedHashMap<>();
    private Queue<Order> pendingOrders = new ArrayDeque<>();

    public void addOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null.");
        }

        if (orders.containsKey(order.getOrderId())) {
            throw new IllegalArgumentException("Order ID cannot be duplicated");
        }

        orders.put(order.getOrderId(), order);
    }

    public void addOrderToQueue(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null.");
        }
        pendingOrders.offer(order);
    }


    public void processNextOrder() {
        Order nextOrder = pendingOrders.peek();

        if (nextOrder == null) {
            System.out.println("No pending orders.");
            return;
        }

        if (nextOrder.getOrderStatus() != OrderStatus.PAID) {
            System.out.println("The order hasn't been paid.");
            return;
        }

        pendingOrders.poll();

        nextOrder.setOrderStatus(OrderStatus.PROCESSING);
        System.out.println("Order ID: " + nextOrder.getOrderId()
                + " | Status: " + nextOrder.getOrderStatus());

        nextOrder.setOrderStatus(OrderStatus.COMPLETED);
        System.out.println("Order ID: " + nextOrder.getOrderId()
                + " | Status: " + nextOrder.getOrderStatus());
    }
}