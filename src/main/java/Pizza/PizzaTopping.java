package Pizza;
import java.math.BigDecimal;
public abstract class PizzaTopping {

        private String name;
        private boolean extra;

        // Constructor
        public PizzaTopping(String name, boolean extra) {
            this.name = name;
            this.extra = extra;
        }

        // Getters and setters
        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public boolean isExtra() {
            return extra;
        }

        public void setExtra(boolean extra) {
            this.extra = extra;
        }

        // Abstract method
        public abstract BigDecimal getPrice(int size);

        // Display topping details
        @Override
        public String toString() {
            return name + (extra ? " (Extra)" : "");
        }
    }


