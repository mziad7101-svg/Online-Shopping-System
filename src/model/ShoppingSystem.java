package model;

import service.ProductManager;
import service.CustomerManager;
import service.OrderManager;

import java.util.Optional;
import java.util.ArrayList;
import java.util.function.Predicate;

public class ShoppingSystem {
    private final ProductManager productManager = new ProductManager();
    private final CustomerManager customerManager = new CustomerManager();
    private final OrderManager orderManager = new OrderManager();

    public void addCustomer(Customer customer) {
        customerManager.addCustomer(customer);
    }

    public Optional<Customer> findCustomerByEmail(String email) {
        return customerManager.findCustomerByEmail(email);
    }

    public void addProduct(Product product) {
        productManager.addProduct(product);
    }

    public Optional<Product> findProduct(String productName) {
        return productManager.findProduct(productName);
    }

    public Optional<Product> findProductById(int productID) {
        return productManager.findProductById(productID);
    }

    public ArrayList<Product> getProductsSortedByPrice() {
        return productManager.getProductsSortedByPrice();
    }

    public ArrayList<Product> getProductsSortedByName() {
        return productManager.getProductsSortedByName();
    }

    public ArrayList<Product> getTop3ExpensiveProducts() {
        return productManager.getTop3ExpensiveProducts();
    }

    public ArrayList<Product> getTop3CheapestProducts() {
        return productManager.getTop3CheapestProducts();
    }

    public ArrayList<Product> filterProducts(Predicate<Product> condition) {
        return productManager.filterProducts(condition);
    }

    public void addOrder(Order order) {
        orderManager.addOrder(order);
    }

    public void addOrderToQueue(Order order) {
        orderManager.addOrderToQueue(order);
    }

    public void processNextOrder() {
        orderManager.processNextOrder();
    }

}