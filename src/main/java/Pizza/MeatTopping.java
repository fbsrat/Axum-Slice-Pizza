package Pizza;

public class MeatTopping extends PizzaTopping {
    // Constructor
    public MeatTopping(String name, boolean extra) {
        super(name, extra);
    }

    // Calculate meat topping price
    @Override
    public double getPrice(int size) {

        switch (size) {
            case 8:
                return 1.00 + (isExtra() ? 0.50 : 0);

            case 12:
                return 2.00 + (isExtra() ? 1.00 : 0);

            case 16:
                return 3.00 + (isExtra() ? 1.50 : 0);

            default:
                throw new IllegalArgumentException("Invalid pizza size");
        }
    }
}



