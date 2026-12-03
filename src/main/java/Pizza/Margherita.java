package Pizza;

public class Margherita extends Pizza {

        public Margherita() {

            super(12, "Regular", false);

            addTopping(new CheeseTopping("Mozzarella", false));

            addTopping(new RegularTopping("Tomatoes", false));
            addTopping(new RegularTopping("Basil", false));

            addSauce("Marinara");
            addSauce("Olive Oil");
        }
    }


