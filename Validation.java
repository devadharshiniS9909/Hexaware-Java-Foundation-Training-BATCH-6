
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

class Order {
    int id;
    double amount;
    String pincode;
    boolean stockAvailable;
    boolean couponValid;
    String paymentMode;

    Order(int id, double amount, String pincode,
          boolean stockAvailable, boolean couponValid, String paymentMode) {
        this.id = id;
        this.amount = amount;
        this.pincode = pincode;
        this.stockAvailable = stockAvailable;
        this.couponValid = couponValid;
        this.paymentMode = paymentMode;
    }

    public String toString() {
        return "Order " + id + " Amount: " + amount;
    }
}

public class Validation {
    public static void main(String[] args) {

        // 1. Create 5 Predicates

        Predicate<Order> amountRule = o -> o.amount > 0;

        Predicate<Order> pincodeRule = o -> o.pincode.matches("[0-9]{6}");

        Predicate<Order> stockRule = o -> o.stockAvailable;

        Predicate<Order> couponRule = o -> o.couponValid;

        Predicate<Order> paymentRule = o ->
                o.paymentMode.equals("UPI") ||
                        o.paymentMode.equals("CARD");

        // 2. Combine Predicates using and, or and negate

        Predicate<Order> allRules = amountRule
                .and(pincodeRule)
                .and(stockRule)
                .and(couponRule)
                .and(paymentRule);

        Predicate<Order> validPayment = paymentRule.or(couponRule);

        Predicate<Order> invalidStock = stockRule.negate();

        // 10 Test Orders

        List<Order> orders = Arrays.asList(
                new Order(1, 1000, "621001", true, true, "UPI"),
                new Order(2, 2000, "641001", true, true, "CARD"),
                new Order(3, -500, "621001", true, true, "UPI"),
                new Order(4, 1500, "123", true, true, "CARD"),
                new Order(5, 3000, "641002", false, true, "UPI"),
                new Order(6, 500, "621002", true, false, "CASH"),
                new Order(7, 2500, "641003", true, true, "UPI"),
                new Order(8, 1000, "641004", true, false, "CARD"),
                new Order(9, 4000, "641005", false, false, "CASH"),
                new Order(10, 2000, "621003", true, true, "CARD")
        );

        System.out.println("1. VALID ORDERS");

        List<Order> validOrders = orders.stream()
                .filter(allRules)
                .collect(Collectors.toList());

        validOrders.forEach(System.out::println);

        System.out.println("\nUSING OR");
        orders.stream()
                .filter(validPayment)
                .forEach(o -> System.out.println(o.id));

        System.out.println("\nUSING NEGATE");
        orders.stream()
                .filter(invalidStock)
                .forEach(o -> System.out.println(o.id));

        // 3. Function, BiFunction and UnaryOperator

        Function<Order, Double> discount =
                o -> o.amount * 0.10;

        BiFunction<Order, Double, Double> payable =
                (o, d) -> o.amount - d;

        UnaryOperator<Double> tax =
                amount -> amount + (amount * 0.18);

        System.out.println("\n2. PAYMENT CALCULATION");

        for (Order o : validOrders) {
            double d = discount.apply(o);
            double finalAmount = payable.apply(o, d);
            double total = tax.apply(finalAmount);

            System.out.println("Order: " + o.id);
            System.out.println("Discount: " + d);
            System.out.println("Payable: " + finalAmount);
            System.out.println("With Tax: " + total);
        }

        // 4. Optional instead of null

        System.out.println("\n3. OPTIONAL");

        Optional<Order> result = findOrderById(orders, 7);

        result.map(o -> o.amount)
                .ifPresent(a -> System.out.println("Amount: " + a));

        Order order = findOrderById(orders, 20)
                .orElse(new Order(0, 0, "", false, false, ""));

        System.out.println("Using orElse: " + order.id);

        try {
            Order found = findOrderById(orders, 20)
                    .orElseThrow(() -> new RuntimeException("Order not found"));

            System.out.println(found);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }

        // 5. Anonymous class and Lambda

        System.out.println("\n4. LAMBDA");

        Runnable r1 = new Runnable() {
            public void run() {
                System.out.println("Anonymous inner class");
            }
        };

        r1.run();

        Runnable r2 = () -> System.out.println("Lambda expression");

        r2.run();

        int value = 100;

        Runnable r3 = () -> System.out.println("Value: " + value);

        r3.run();
    }

    static Optional<Order> findOrderById(List<Order> orders, int id) {
        return orders.stream()
                .filter(o -> o.id == id)
                .findFirst();
    }
}

