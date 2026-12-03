package Pizza;

public class RegularTopping extends PizzaTopping {

    // Constructor
    public RegularTopping(String name, boolean extra) {
        super(name, extra);
    }

    // Calculate regular topping price
    @Override
    public double getPrice(int size) {
        return 0.0;
    }


}
