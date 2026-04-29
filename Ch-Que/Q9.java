import java.util.*;

abstract class Product {
    int productId;
    String name;
    double price;
    int quantity;

    Product(int productId, String name, double price, int quantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    abstract void display();
}

class Electronics extends Product {
    int warrantyInMonths;

    Electronics(int productId, String name, double price, int quantity, int warrantyInMonths) {
        super(productId, name, price, quantity);
        this.warrantyInMonths = warrantyInMonths;
    }

    @Override
    void display() {
        System.out.println("Electronics - ID: " + productId + ", Name: " + name + ", Price: $" + price +
                           ", Quantity: " + quantity + ", Warranty: " + warrantyInMonths + " months");
    }
}

class Grocery extends Product {
    String expiryDate;

    Grocery(int productId, String name, double price, int quantity, String expiryDate) {
        super(productId, name, price, quantity);
        this.expiryDate = expiryDate;
    }

    @Override
    void display() {
        System.out.println("Grocery - ID: " + productId + ", Name: " + name + ", Price: $" + price +
                           ", Quantity: " + quantity + ", Expiry Date: " + expiryDate);
    }
}

class Store {
    List<Product> inventory = new ArrayList<>();

    void addProduct(Product p) {
        inventory.add(p);
        System.out.println("Product added successfully!");
    }

    void displayAll() {
        for (Product p : inventory) {
            p.display();
        }
    }

    Product findProductById(int id) {
        for (Product p : inventory) {
            if (p.productId == id) return p;
        }
        return null;
    }

    void updateQuantity(int id, int newQuantity) {
        Product p = findProductById(id);
        if (p != null) {
            p.quantity = newQuantity;
            System.out.println("Quantity updated successfully!");
        } else {
            System.out.println("Product not found!");
        }
    }

    double totalInventoryValue() {
        double total = 0;
        for (Product p : inventory) {
            total += p.price * p.quantity;
        }
        return total;
    }
}

public class Main {
    public static void main(String[] args) {
        Store store = new Store();

        // Sample products
        Electronics e1 = new Electronics(101, "Laptop", 800, 5, 24);
        Grocery g1 = new Grocery(201, "Milk", 2.5, 50, "2025-10-20");

        store.addProduct(e1);
        store.addProduct(g1);

        System.out.println("\nAll Products:");
        store.displayAll();

        System.out.println("\nSearching for product ID 101:");
        Product search = store.findProductById(101);
        if (search != null) search.display();
        else System.out.println("Product not found.");

        System.out.println("\nUpdating quantity of product ID 201 to 60:");
        store.updateQuantity(201, 60);

        System.out.println("\nAll Products after update:");
        store.displayAll();

        System.out.println("\nTotal Inventory Value: $" + store.totalInventoryValue());
    }
}

