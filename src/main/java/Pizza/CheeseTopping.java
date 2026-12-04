package Pizza;

import java.math.BigDecimal;

public class CheeseTopping extends PizzaTopping {
        // Constructor
        public CheeseTopping(String name, boolean extra) {
            super(name, extra);
        }

        // Calculate cheese topping price
        @Override
        public BigDecimal getPrice(int size) {
            BigDecimal price = switch (size) {
                case 8 -> Price.SMALL_CHEESE.getPrice();
                case 12 -> Price.MEDIUM_CHEESE.getPrice();
                case 16 -> Price.LARGE_CHEESE.getPrice();
                default -> BigDecimal.ZERO;
            };

            if (isExtra()) {
                price = price.add(switch (size) {
                    case 8 -> Price.SMALL_EXTRA_CHEESE.getPrice();
                    case 12 -> Price.MEDIUM_EXTRA_CHEESE.getPrice();
                    case 16 -> Price.LARGE_EXTRA_CHEESE.getPrice();
                    default -> BigDecimal.ZERO;
                });
            }

            return price;
        }


        }




