
import java.util.ArrayList;
import java.util.stream.Collectors;

public class Order {
    private ArrayList<Product> products;

    // Constructor
    public Order() {
        this.products = new ArrayList<>();
    }

    // Getter
    public ArrayList<Product> getProducts() {
        return products;
    }

    // Add product
    public void addProduct(Product product) {
        products.add(product);
    }

    // Remove product
    public void removeProduct(Product product) {
        products.remove(product);
    }

    // Calculate total price using Stream
    public double getTotalPrice() {
        return products.stream()
                .mapToDouble(Product::getPrice)
                .sum();
    }

    // Check if order is empty
    public boolean isEmpty() {
        return products.isEmpty();
    }

    // Cancel order
    public void cancelOrder() {
        products.clear();
    }

    // Display all products using Stream
    public String displayProducts() {
        return products.stream()
                .map(Product::toString)
                .collect(Collectors.joining("\n----------------\n"));
    }

    // Display complete order
    @Override
    public String toString() {
        return "===== AXUM-SLICE PIZZA =====\n" +
                displayProducts() +
                "\n============================" +
                "\nTotal: $" + String.format("%.2f", getTotalPrice());
    }
}