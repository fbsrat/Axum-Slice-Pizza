package Pizza;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.stream.Collectors;
public class Order {
    private ArrayList<Product>products;

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    private String paymentMethod;
    public String getOrderType() {
        return orderType;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    // Constructor
    private String orderType;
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
    public BigDecimal getTotalPrice() {

        return products.stream()
                .map(Product::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // Calculate tax
    public BigDecimal getTax() {

        return getTotalPrice()
                .multiply(Price.TAX_RATE.getPrice());
    }

    // Calculate final total
    public BigDecimal getTotalWithTax() {

        return getTotalPrice().add(getTax());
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
                "Pizza.Order Type: " + getOrderType() +
                "\nPayment Method: " + getPaymentMethod() +
                "\n============================\n" +
                displayProducts() +
                "\n============================" +
                "\nSubtotal: $" + String.format("%.2f", getTotalPrice()) +
                "\nTax (10%): $" + String.format("%.2f", getTax()) +
                "\nTotal: $" + String.format("%.2f", getTotalWithTax());
    }
}