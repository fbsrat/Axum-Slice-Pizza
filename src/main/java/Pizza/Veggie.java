package Pizza;

public class Veggie extends Pizza {
        public Veggie() {

            super(8, "Regular", false);

            addTopping(new RegularTopping("Bell Peppers", false));

            addTopping(new RegularTopping("Spinach", false));

            addTopping(new RegularTopping("Olives", false));

            addTopping(new RegularTopping("Onions", false));

            addTopping(new CheeseTopping("Mozzarella", false));

            addSauce("Marinara");
        }
    }



