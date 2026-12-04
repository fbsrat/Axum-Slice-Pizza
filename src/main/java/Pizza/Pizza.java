package Pizza;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.stream.Collectors;
public class Pizza implements Product {
    private int size;
    private String crust;
    private boolean stuffedCrust;
    private ArrayList<PizzaTopping> toppings;
    private ArrayList<String> sauces;
    private ArrayList<String> sides;
    // Constructor
    public Pizza(int size, String crust, boolean stuffedCrust) {
        this.size = size;
        this.crust = crust;
        this.stuffedCrust = stuffedCrust;
        this.toppings = new ArrayList<>();
        this.sauces = new ArrayList<>();
        this.sides = new ArrayList<>();
    }
    // Getters and setters
    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public String getCrust() {
        return crust;
    }

    public void setCrust(String crust) {
        this.crust = crust;
    }

    public boolean isStuffedCrust() {
        return stuffedCrust;
    }

    public void setStuffedCrust(boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
    }

    public ArrayList<PizzaTopping> getToppings() {
        return toppings;
    }

    public ArrayList<String> getSauces() {
        return sauces;
    }

    public ArrayList<String> getSides() {
        return sides;
    }

    // Add and remove toppings
    public void addTopping(PizzaTopping topping) {
        toppings.add(topping);
    }

    public void removeTopping(PizzaTopping topping) {
        toppings.remove(topping);
    }

    // Add and remove sauces
    public void addSauce(String sauce) {
        sauces.add(sauce);
    }

    public void removeSauce(String sauce) {
        sauces.remove(sauce);
    }

    // Add and remove sides
    public void addSide(String side) {
        sides.add(side);
    }

    public void removeSide(String side) {
        sides.remove(side);
    }

    // Calculate base pizza price
    public BigDecimal getBasePrice() {
        return switch (size) {
            case 8 -> Price.SMALL_PIZZA.getPrice();
            case 12 -> Price.MEDIUM_PIZZA.getPrice();
            case 16 -> Price.LARGE_PIZZA.getPrice();
            default -> throw new IllegalArgumentException("Invalid pizza size");
        };
    }

    // Calculate total price using Streams
    @Override
    public BigDecimal getPrice() {

        BigDecimal toppingsPrice = toppings.stream()
                .map(topping -> topping.getPrice(size))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return getBasePrice().add(toppingsPrice);
    }

    // Display toppings using Streams
    public String displayToppings() {
        return toppings.stream()
                .map(PizzaTopping::toString)
                .collect(Collectors.joining(", "));
    }

    // Display sauces
    public String displaySauces() {
        return String.join(", ", sauces);
    }

    // Display sides using Streams
    public String displaySides() {
        return sides.stream()
                .collect(Collectors.joining(", "));
    }

    // Display complete pizza details
    @Override
    public String toString() {
        return "Pizza.Pizza Size: " + size + " inches" +
                "\nCrust: " + crust +
                "\nStuffed Crust: " + (stuffedCrust ? "Yes" : "No") +
                "\nToppings: " + displayToppings() +
                "\nSauces: " + displaySauces() +
                "\nSides: " + displaySides() +
                "\nPrice: $" + String.format("%.2f", getPrice());
    }
}