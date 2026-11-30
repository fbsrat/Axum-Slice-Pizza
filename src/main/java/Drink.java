public class Drink implements Product{

        private String size;
        private String flavor;

        // Constructor
        public Drink(String size, String flavor) {
            this.size = size;
            this.flavor = flavor;
        }

        // Getters and setters
        public String getSize() {
            return size;
        }

        public void setSize(String size) {
            this.size = size;
        }

        public String getFlavor() {
            return flavor;
        }

        public void setFlavor(String flavor) {
            this.flavor = flavor;
        }

        // Calculate drink price
        @Override
        public double getPrice() {

            switch (size.toLowerCase()) {
                case "small":
                    return 2.00;

                case "medium":
                    return 2.50;

                case "large":
                    return 3.00;

                default:
                    throw new IllegalArgumentException("Invalid drink size");
            }
        }

        // Display drink details
        @Override
        public String toString() {
            return "Drink: " + flavor +
                    "\nSize: " + size +
                    "\nPrice: $" + String.format("%.2f", getPrice());
        }
    }


