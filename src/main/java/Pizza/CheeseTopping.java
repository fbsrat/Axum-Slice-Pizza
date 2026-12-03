package Pizza;

public class CheeseTopping extends PizzaTopping {
        // Constructor
        public CheeseTopping(String name, boolean extra) {
            super(name, extra);
        }

        // Calculate cheese topping price
        @Override
        public double getPrice(int size) {

            switch (size) {
                case 8:
                    return 0.75 + (isExtra() ? 0.30 : 0);

                case 12:
                    return 1.50 + (isExtra() ? 0.60 : 0);

                case 16:
                    return 2.25 + (isExtra() ? 0.90 : 0);

                default:
                    throw new IllegalArgumentException("Invalid pizza size");
            }
        }
    }



