
import java.util.*;

class Product implements Comparable<Product> {
    String sku;
    String name;
    String category;
    int stock;

    Product(String sku, String name, String category, int stock) {
        this.sku = sku;
        this.name = name;
        this.category = category;
        this.stock = stock;
    }

    public int compareTo(Product p) {
        return this.name.compareTo(p.name);
    }

    public String toString() {
        return sku + " " + name + " " + category + " Stock: " + stock;
    }
}

class Supplier implements Comparable<Supplier> {
    int id;
    String name;

    Supplier(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int compareTo(Supplier s) {
        return this.name.compareTo(s.name);
    }

    public String toString() {
        return id + " " + name;
    }
}

class Repository<T extends Comparable<T>> {
    ArrayList<T> list = new ArrayList<>();

    void add(T item) {
        list.add(item);
    }

    void display() {
        Collections.sort(list);
        for (T item : list) {
            System.out.println(item);
        }
    }
}

public class Inventory {
    public static void main(String[] args) {

        // 1. HashMap Inventory

        HashMap<String, Product> inventory = new HashMap<>();

        inventory.put("P101", new Product("P101", "Laptop", "Electronics", 5));
        inventory.put("P102", new Product("P102", "Mouse", "Electronics", 20));
        inventory.put("P103", new Product("P103", "Chair", "Furniture", 3));
        inventory.put("P104", new Product("P104", "Table", "Furniture", 15));
        inventory.put("P105", new Product("P105", "Keyboard", "Electronics", 4));

        System.out.println("1. INVENTORY");
        for (Product p : inventory.values()) {
            System.out.println(p);
        }

        // Add product

        inventory.put("P106", new Product("P106", "Phone", "Electronics", 10));

        // Update stock

        inventory.get("P101").stock = 2;

        // Remove product

        inventory.remove("P104");

        // Low stock listing

        System.out.println("\nLOW STOCK PRODUCTS");
        for (Product p : inventory.values()) {
            if (p.stock < 5) {
                System.out.println(p);
            }
        }

        // 2. Sorting Products

        ArrayList<Product> products = new ArrayList<>(inventory.values());

        products.sort(
                Comparator.comparing((Product p) -> p.category)
                        .thenComparing(Comparator.comparingInt((Product p) -> p.stock).reversed())
                        .thenComparing(p -> p.name)
        );

        System.out.println("\n2. SORT BY CATEGORY, STOCK AND NAME");
        for (Product p : products) {
            System.out.println(p);
        }

        // Comparable sorting by name

        Collections.sort(products);

        System.out.println("\nSORT USING COMPARABLE (NAME)");
        for (Product p : products) {
            System.out.println(p);
        }

        // 3. ArrayDeque Recent Activity Log

        ArrayDeque<String> activities = new ArrayDeque<>();

        for (int i = 1; i <= 12; i++) {
            activities.addFirst("Stock movement " + i);

            if (activities.size() > 10) {
                activities.removeLast();
            }
        }

        System.out.println("\n3. LAST 10 STOCK MOVEMENTS");
        for (String activity : activities) {
            System.out.println(activity);
        }

        // 4. Generic Repository

        System.out.println("\n4. PRODUCT REPOSITORY");

        Repository<Product> productRepo = new Repository<>();

        productRepo.add(new Product("P201", "Monitor", "Electronics", 8));
        productRepo.add(new Product("P202", "Desk", "Furniture", 12));

        productRepo.display();

        System.out.println("\nSUPPLIER REPOSITORY");

        Repository<Supplier> supplierRepo = new Repository<>();

        supplierRepo.add(new Supplier(2, "Zara Suppliers"));
        supplierRepo.add(new Supplier(1, "ABC Suppliers"));

        supplierRepo.display();

        // 5. Autoboxing and Integer Cache

        System.out.println("\n5. AUTOBOXING AND INTEGER CACHE");

        int a = 10;
        Integer b = a;

        System.out.println("Autoboxing: " + b);

        Integer x = 100;
        Integer y = 100;

        Integer m = 200;
        Integer n = 200;

        System.out.println("x == y: " + (x == y));
        System.out.println("m == n: " + (m == n));

        System.out.println("m.equals(n): " + m.equals(n));
    }
}

