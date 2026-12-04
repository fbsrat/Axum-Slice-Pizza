package Pizza;
import java.math.BigDecimal;
public enum Price {
        // Pizza base prices
        SMALL_PIZZA("8.50"),
        MEDIUM_PIZZA("12.00"),
        LARGE_PIZZA("16.50"),

        // Meat topping prices
        SMALL_MEAT("1.00"),
        MEDIUM_MEAT("2.00"),
        LARGE_MEAT("3.00"),

        // Extra meat prices
        SMALL_EXTRA_MEAT("0.50"),
        MEDIUM_EXTRA_MEAT("1.00"),
        LARGE_EXTRA_MEAT("1.50"),

        // Cheese topping prices
        SMALL_CHEESE("0.75"),
        MEDIUM_CHEESE("1.50"),
        LARGE_CHEESE("2.25"),

        // Extra cheese prices
        SMALL_EXTRA_CHEESE("0.30"),
        MEDIUM_EXTRA_CHEESE("0.60"),
        LARGE_EXTRA_CHEESE("0.90"),

        // Drink prices
        SMALL_DRINK("2.00"),
        MEDIUM_DRINK("2.50"),
        LARGE_DRINK("3.00"),

        // Side prices
        GARLIC_KNOTS("1.50"),

        // Free items
        REGULAR_TOPPING("0.00"),
        SAUCE("0.00"),
        STUFFED_CRUST("0.00"),
        RED_PEPPER("0.00"),
        PARMESAN_SIDE("0.00"),

        // Tax rate
        TAX_RATE("0.10");

        private final BigDecimal price;

        // Constructor
        Price(String price) {
            this.price = new BigDecimal(price);
        }

        // Getter
        public BigDecimal getPrice() {
            return price;
        }
    }

