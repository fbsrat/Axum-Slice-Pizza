package Pizza;

import java.math.BigDecimal;

public class MeatTopping extends PizzaTopping {
    // Constructor
    public MeatTopping(String name, boolean extra) {
        super(name, extra);
    }
    // Calculate meat topping price
    @Override
    public BigDecimal getPrice(int size) {

        BigDecimal price = switch (size) {
            case 8 -> Price.SMALL_MEAT.getPrice();
            case 12 -> Price.MEDIUM_MEAT.getPrice();
            case 16 -> Price.LARGE_MEAT.getPrice();
            default -> BigDecimal.ZERO;
        };

        if (isExtra()) {
            price = price.add(switch (size) {
                case 8 -> Price.SMALL_EXTRA_MEAT.getPrice();
                case 12 -> Price.MEDIUM_EXTRA_MEAT.getPrice();
                case 16 -> Price.LARGE_EXTRA_MEAT.getPrice();
                default -> BigDecimal.ZERO;
            });
        }

        return price;
    }
    }




