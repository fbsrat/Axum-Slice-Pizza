package Drink;
import Pizza.Price;
import Pizza.Product;

import java.math.BigDecimal;

public class Drink implements Product {

        private String size;
        private String flavor;

    private boolean ice;

        // Constructor
        public Drink(String size, String flavor,boolean ice ) {
            this.size = size;
            this.flavor = flavor;
            this.ice=ice;
        }

        // Getters and setters
        public String getSize() {
            return size;
        }

        public void setSize(String size) {
            this.size = size;
        }

        public String getFlavor() {
            return flavor;
        }

        public void setFlavor(String flavor) {
            this.flavor = flavor;
        }

    public boolean isIce() {
        return ice;
    }

    public void setIce(boolean ice) {
        this.ice = ice;
    }

        // Calculate drink price
        @Override
        public BigDecimal getPrice() {

            return switch (size.toLowerCase()) {
                case "small" -> Price.SMALL_DRINK.getPrice();
                case "medium" -> Price.MEDIUM_DRINK.getPrice();
                case "large" -> Price.LARGE_DRINK.getPrice();

                default -> throw new IllegalArgumentException(
                        "Invalid drink size");
            };
        }

        // Display drink details
        @Override
        public String toString() {
                return "Drink.Drink: " + flavor +
                        "\nSize: " + size +
                        "\nIce: " + (ice ? "Yes" : "No") +
                        "\nPrice: $" + String.format("%.2f", getPrice());
        }
    }


