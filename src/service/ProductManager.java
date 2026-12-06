package service;

import model.Product;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class ProductManager {
    private LinkedHashMap<Integer, Product> products = new LinkedHashMap<>();
    private static final Comparator<Product> byPrice = Comparator.comparingDouble(Product::getPriceOfProduct).reversed();
    private static final int TOP_PRODUCT_LIMIT = 3;

    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }
        if (products.containsKey(product.getProductId())) {
            throw new IllegalArgumentException("Product ID cannot be duplicated.");
        }

        products.put(product.getProductId(), product);
    }

    public Optional<Product> findProduct(String productName) {
        if (productName == null || productName.trim().isEmpty()) {
            return Optional.empty();
        }
        String searchName = productName.trim().toLowerCase();

        for (Product p : products.values()) {
            if (p.getProductName().trim().toLowerCase().equals(searchName)) {
                return Optional.of(p);
            }
        }

        for (Product p : products.values()) {
            if (p.getProductName().trim().toLowerCase().contains(searchName)) {
                return Optional.of(p);
            }
        }
        return Optional.empty();
    }

    public Optional<Product> findProductById(int productID) {
        if (productID == 0 || productID < 0) {
            throw new IllegalArgumentException("Enter a Positive Product ID.");
        }
        Optional<Product> check = Optional.ofNullable(products.get(productID));
        return check;
    }

    public ArrayList<Product> getProductsSortedByPrice() {
        ArrayList<Product> productArrayListByPrice = new ArrayList<>(products.values());
        productArrayListByPrice.sort(byPrice);
        return productArrayListByPrice;
    }

    public ArrayList<Product> getProductsSortedByName() {
        ArrayList<Product> productArrayListByName = new ArrayList<>(products.values());
        productArrayListByName.sort(Comparator.comparing(Product::getProductName, String.CASE_INSENSITIVE_ORDER));
        return productArrayListByName;
    }

    public ArrayList<Product> getTop3ExpensiveProducts() {
        PriorityQueue<Product> productPriorityQueue = new PriorityQueue<>(Comparator.comparingDouble(Product::getPriceOfProduct));
        for (Product p : products.values()) {
            if (productPriorityQueue.size() < TOP_PRODUCT_LIMIT) {
                productPriorityQueue.offer(p);
            } else {
                if (productPriorityQueue.peek().getPriceOfProduct() < p.getPriceOfProduct()) {
                    productPriorityQueue.poll();
                    productPriorityQueue.offer(p);
                }
            }
        }
        ArrayList<Product> result = new ArrayList<>(productPriorityQueue);
        result.sort(byPrice);
        return result;
    }

    public ArrayList<Product> getTop3CheapestProducts() {
        PriorityQueue<Product> productPriorityQueue = new PriorityQueue<>(Comparator.comparingDouble(Product::getPriceOfProduct).reversed());
        for (Product p : products.values()) {
            if (productPriorityQueue.size() < TOP_PRODUCT_LIMIT) {
                productPriorityQueue.offer(p);
            } else {
                if (productPriorityQueue.peek().getPriceOfProduct() > p.getPriceOfProduct()) {
                    productPriorityQueue.poll();
                    productPriorityQueue.offer(p);
                }
            }
        }
        ArrayList<Product> result = new ArrayList<>(productPriorityQueue);
        result.sort(Comparator.comparingDouble(Product::getPriceOfProduct));
        return result;
    }

    public ArrayList<Product> filterProducts(Predicate<Product> condition) {
        return products.values().stream()
                .filter(condition).collect(Collectors.toCollection(ArrayList::new));
    }
}