package Pizza;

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
        public double getPrice() {
            return quantity * 1.50;
        }

        // Display details
        @Override
        public String toString() {
            return "Garlic Knots" +
                    "\nQuantity: " + quantity +
                    "\nPrice: $" + String.format("%.2f", getPrice());
        }
    }


