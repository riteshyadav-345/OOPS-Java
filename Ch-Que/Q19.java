public import java.util.*;

class Product {
    private int productId;
    private String name;
    private double price;

    public Product(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    // Getters
    public int getProductId() { return productId; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    public void displayProduct() {
        System.out.println("ID: " + productId + ", Name: " + name + ", Price: ₹" + price);
    }
}

class Cart {
    private List<Product> products = new ArrayList<>();

    public void addToCart(Product p) {
        products.add(p);
        System.out.println("✅ Added to cart: " + p.getName());
    }

    public void removeFromCart(int productId) {
        boolean removed = products.removeIf(p -> p.getProductId() == productId);
        if (removed) {
            System.out.println("❌ Removed product ID: " + productId);
        } else {
            System.out.println("Product not found in cart.");
        }
    }

    public double calculateTotal() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }
        return total;
    }

    public void displayCart() {
        if (products.isEmpty()) {
            System.out.println("🛒 Cart is empty.");
        } else {
            System.out.println("🛍️ Products in Cart:");
            for (Product p : products) {
                p.displayProduct();
            }
            System.out.println("💰 Total: ₹" + calculateTotal());
        }
    }
}

public class ShoppingCartApp {
    public static void main(String[] args) {
        Product p1 = new Product(101, "Laptop", 55000);
        Product p2 = new Product(102, "Headphones", 1500);
        Product p3 = new Product(103, "Mouse", 700);

        Cart cart = new Cart();
        cart.addToCart(p1);
        cart.addToCart(p2);
        cart.addToCart(p3);

        cart.displayCart();

        cart.removeFromCart(102); // Remove Headphones
        cart.displayCart();
    }
}
 
