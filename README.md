# Online Shopping System

A console-based Online Shopping System built using Java 25 and Object-Oriented Programming (OOP) concepts.

The application allows customers to register, log in, browse and search products, filter products by different criteria, manage their shopping carts, undo and redo cart additions, and place orders using simulated payment methods.

## Features

- Register customers and log in using email.
- Browse products sorted by price or name.
- Search for products by name.
- View the top 3 most expensive products.
- View the top 3 cheapest products.
- View recently searched products.
- Filter products by maximum price.
- Filter products by minimum price.
- Filter products within a price range.
- View available products (in-stock products).
- Add products to the shopping cart.
- Check product availability and stock.
- Calculate cart and order totals.
- Undo and redo cart additions.
- Create orders from shopping carts.
- Choose between Credit Card and Cash On Delivery.
- Update product stock after successful simulated payment.
- Track customer order history during the current session.
- Use Java Streams to calculate cart and order totals.
- Use Java Streams to filter products and copy cart items when creating orders.

## OOP Concepts Used

- **Encapsulation:** Protecting object state and providing controlled access through methods.
- **Inheritance:** `Customer` and `Admin` extend the abstract `User` class.
- **Polymorphism:** Different payment implementations are used through the `Payment` interface.
- **Abstraction:** The abstract `User` class provides shared user information.
- **Interfaces:** The `Payment` interface defines the payment operation.
- **Functional Interfaces:** The `Payment` interface is marked with `@FunctionalInterface`.
- **Composition:** Customer owns a Cart, Cart contains CartItems, and Order creates independent CartItem objects based on the customer's cart.
- **Method Overriding:** Used in methods such as `toString()` and payment implementations.
- **Enums:** `OrderStatus` represents order states.

## Data Structures Used

| Data Structure | Used In | Why It Was Chosen | Typical Time Complexity |
|---|---|---|---|
| `ArrayList` | Cart items, order items, order history, and sorted product lists | Dynamic storage and easy iteration | Access: O(1), Search: O(n), Append: O(1) amortized |
| `Stack` | Cart undo and redo | Follows LIFO (Last In, First Out) | Push / Pop / Peek: O(1) |
| `LinkedHashMap` | Products, customers, and orders | Stores objects by unique IDs and preserves insertion order | Put / Get / Contains: O(1) average |
| `HashSet` | Registered customer emails | Efficient duplicate checks | Add / Contains: O(1) average |
| `Deque` (`ArrayDeque`) | Recently searched products | Efficient operations at both ends | Add / Remove at ends: O(1) amortized |
| `Queue` (`ArrayDeque`) | Pending orders | Maintains FIFO (First In, First Out) processing order | Offer / Peek / Poll: O(1) amortized |
| `PriorityQueue` | Top 3 most expensive and cheapest products | Maintains the best candidates while scanning products | Offer / Poll: O(log k), Peek: O(1) |

*Note: Complexities are typical average or amortized bounds. The queue-processing methods are implemented but are not connected to the main application flow.*

## Java Features and Sorting

- **Lambda Expressions:** Used with functional interfaces and collection operations.
- **Method References:** Used to simplify operations such as printing order history.
- **Predicate:** Used to filter products based on conditions such as price and stock availability.
- **Stream API:** Used for cart and order total calculations, product filtering, and copying cart items.
- **Primitive Streams:** `mapToDouble()` is used for numerical calculations, while `sum()` calculates total values.
- **Stream Operations:** `filter()`, `map()`, and `collect()` are used to process and transform collections.
- **Collectors:** `Collectors.toCollection()` is used to collect Stream results into a new `ArrayList`.
- **Optional:** Used in product and customer lookup methods to represent values that may be unavailable instead of returning `null`.
- **Iterator:** Used to traverse recently searched products.
- **`descendingIterator()`:** Displays recent searches from newest to oldest.
- **Comparator:** Defines product ordering by price and name, and ordering for top-three product selection.
- **List Sorting:** Uses the `List.sort()` method to sort collections.
- **StringBuilder:** Used to build the order summary in `Order.toString()`.

## Software Design Principles

- **Single Responsibility Principle (SRP):** Separating responsibilities across service and manager classes.
- **Separation of Concerns:** Organizing the application into model, service, and payment packages.
- **DRY (Don't Repeat Yourself):** Reducing unnecessary code duplication.
- **Reduced Coupling:** Organizing dependencies between application components.

## Design Patterns

- **Strategy Pattern:** Different payment methods implement the `Payment` interface, allowing payment behavior to vary.
- **Factory Pattern:** `PaymentFactory` creates the selected payment implementation.
- **Facade Pattern:** `ShoppingSystem` provides a simplified interface to application services.

## Payment Methods

### Credit Card

Simulates credit card payment. The implementation checks the card number format and length but does not connect to a real payment provider.

### Cash On Delivery

Simulates successful payment confirmation for Cash On Delivery.

**Important:** All payment processing is simulated for learning purposes. No real financial transactions are performed.

## Order Processing

1. The customer adds products to the cart.
2. The system checks product availability and requested quantities.
3. The system calculates the total order price.
4. An order is created with the `PENDING` status.
5. The customer selects a payment method.
6. The payment method simulates the payment result.
7. After successful payment, product stock is reduced.
8. The order status changes to `PAID`.
9. The order is added to the customer's order history.
10. The cart is cleared after successful payment.

A FIFO queue for pending-order processing is implemented, but it is not yet integrated into the main console flow.

## Project Structure

```text
OSS/
├── README.md
├── .gitignore
├── src/
│   ├── Main.java
│   ├── model/
│   │   ├── Admin.java
│   │   ├── Cart.java
│   │   ├── CartAction.java
│   │   ├── CartItem.java
│   │   ├── Customer.java
│   │   ├── Order.java
│   │   ├── OrderStatus.java
│   │   ├── Product.java
│   │   └── User.java
│   ├── service/
│   │   ├── ShoppingSystem.java
│   │   ├── ProductManager.java
│   │   ├── CustomerManager.java
│   │   ├── OrderManager.java
│   │   └── CheckoutService.java
│   └── Payment/
│       ├── CashOnDelivery.java
│       ├── CreditCardPayment.java
│       ├── Payment.java
│       └── PaymentFactory.java
└── lib/
```

## Technologies Used

- Java 25 (Eclipse Temurin JDK 25.0.4)
- Java Collections Framework
- Object-Oriented Programming
- Data Structures and Algorithms
- Lambda Expressions
- Functional Interfaces
- Java Stream API
- IntelliJ IDEA
- Git & GitHub

## How to Run

1. Install and configure JDK 25.
2. Clone the repository:

```bash
git clone https://github.com/mziad7101-svg/Online-Shopping-System.git
```

3. Open the project in IntelliJ IDEA.
4. Open `Main.java` inside the `src` directory.
5. Run the `main()` method.
6. Follow the console menu to register, browse products, filter products, manage the cart, and place an order.

The project currently uses IDE configuration rather than a documented Maven or Gradle build setup.

## Known Limitations

- Data is stored in memory and is reset when the application restarts.
- Payment methods are simulations, not real payment integrations.
- Login uses email lookup and does not use passwords.
- The pending-order queue is implemented but not connected to the main application flow.
- `Admin` exists as a class, but administrative operations are not available through the console.
- Email validation is basic and does not verify that an email address exists.
- Cart undo and redo support additions only.
- No automated Java test files are currently included.

## Learning Objectives

This project was developed to practice:

- Object-Oriented Programming in Java.
- Java Collections Framework.
- Data Structures and their time complexities.
- Searching and sorting operations.
- Product filtering using `Predicate`.
- Lambda Expressions and Method References.
- Java Stream API and its intermediate and terminal operations.
- Stack-based undo and redo.
- Queue and Deque operations.
- PriorityQueue for top-three product selection.
- Interfaces and polymorphism.
- Order and payment flow management.
- Software Design Principles and Design Patterns.
- Git, GitHub, branching, and Pull Requests.

## Future Improvements

- Add database persistence.
- Add password-based authentication.
- Integrate a real payment gateway.
- Add automated unit tests.
- Connect the pending-order queue to the main application.
- Implement administrative features.
- Improve checkout error handling and allow order cancellation.

## Author

**Ziad Mohamed**

Computer Science Student | Java Backend Development

[GitHub Profile](https://github.com/mziad7101-svg)