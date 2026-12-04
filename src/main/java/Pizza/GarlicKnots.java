package Pizza;
import java.math.BigDecimal;
public class GarlicKnots implements Product {
        private int quantity;
        // Constructor
        public GarlicKnots(int quantity) {
            this.quantity = quantity;
        }

        // Getter
        public int getQuantity() {
            return quantity;
        }

        // Setter
        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        // Calculate price
        @Override

        public BigDecimal getPrice() {

            return Price.GARLIC_KNOTS.getPrice()
                    .multiply(BigDecimal.valueOf(quantity));
        }
        // Display details
        @Override
        public String toString() {
            return "Garlic Knots" +
                    "\nQuantity: " + quantity +
                    "\nPrice: $" + String.format("%.2f", getPrice());
        }
    }


