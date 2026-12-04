package Pizza;

import java.math.BigDecimal;

public class RegularTopping extends PizzaTopping {

    // Constructor
    public RegularTopping(String name, boolean extra) {
        super(name, extra);
    }

    // Calculate regular topping price
    @Override
    public BigDecimal getPrice(int size) {

        return Price.REGULAR_TOPPING.getPrice();
    }


}
