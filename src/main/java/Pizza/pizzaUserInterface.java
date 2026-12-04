package Pizza;
import Drink.Drink;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.IntStream;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class pizzaUserInterface {
    private static final String RESET = "\u001B[0m";
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String CYAN = "\u001B[36m";
    private static final String PURPLE = "\u001B[35m";

    private final Scanner scanner;
    private Order order;
    private final RecieptFileManager receiptFileManager;

    // Constructor
    public pizzaUserInterface() {
        scanner = new Scanner(System.in);
        receiptFileManager = new RecieptFileManager();
    }

    // 1. Home Screen
    public void displayHomeScreen() {

        while (true) {
            System.out.println(YELLOW + "\n====================================");
            System.out.println("          🍕 AXUM-SLICE PIZZA");
            System.out.println("              ORDER MENU");
            System.out.println("====================================" + RESET);

            System.out.println(CYAN+"1) New Pizza.Order"+RESET);
            System.out.println(PURPLE+"0) Exit"+RESET);

            int choice = readChoice("Select option:👋👋 ", 0, 1);

            if (choice == 1) {
                order = new Order();
                displayOrderScreen();
            } else {
                System.out.println("Thank you for visiting!");
                return;
            }
        }
    }

    // 2. Pizza.Order Screen
    private void displayOrderScreen() {

        while (true) {

            if (!order.isEmpty()) {
                displayShoppingCart();
            }

            System.out.println("\n===== ORDER SCREEN =====");

            String[] options = {
                    CYAN + "🍕 Add Pizza" + RESET,
                    CYAN + "🥤 Add Drink" + RESET,
                    CYAN + "🥖 Add Garlic Knots" + RESET,
                    CYAN + "💳 Checkout" + RESET,
                    PURPLE + "⭐ Add Signature" + RESET
            };



            displayOptions(options);

            System.out.println("0) Cancel Pizza.Order");

            int choice = readChoice(
                    "Select option: ", 0, options.length);

            switch (choice) {

                case 1:
                    addPizza();
                    break;

                case 2:
                    addDrink();
                    break;

                case 3:
                    addGarlicKnots();
                    break;

                case 4:
                    if (checkout()) {
                        return;
                    }
                    break;

                case 5:
                    addSignaturePizza();
                    break;

                case 0:
                    order.cancelOrder();
                    System.out.println("Pizza.Order cancelled.");
                    return;
            }
        }
    }

    // 3. Add Pizza.Pizza Screen
    private void addPizza() {
        System.out.println("\n===== SELECT YOUR CRUST =====");
        String[] crusts = {
              GREEN+"Thin"+RESET,
             PURPLE+"Regular"+RESET,
              CYAN +"Thick"+RESET,
                GREEN+"Cauliflower"+RESET
        };

        displayOptions(crusts);

        int crustChoice = readChoice(
                "Select crust: ", 1, crusts.length);

        String crust = crusts[crustChoice - 1];

        System.out.println("\n===== SELECT PIZZA SIZE =====");

        String[] sizeOptions = {
                GREEN + "🍕     Small   (8 inches)  - $8.50" + RESET,
                CYAN + "🍕🍕   Medium (12 inches) - $12.00" + RESET,
                PURPLE + "🍕🍕🍕 Large  (16 inches) - $16.50" + RESET
        };

        displayOptions(sizeOptions);

        Integer[] sizes = {8, 12, 16};

        int sizeChoice = readChoice(
                "Select size: ", 1, sizes.length);

        int size = sizes[sizeChoice - 1];

        Pizza pizza = new Pizza(size, crust, false);

        selectToppingCategory(pizza);

        selectSauces(pizza);

        selectSides(pizza);

        System.out.println("\n===== STUFFED CRUST =====");

        boolean stuffedCrust = readYesNo(
                "Would you like stuffed crust? (Y/N): ");

        pizza.setStuffedCrust(stuffedCrust);

        order.addProduct(pizza);

        System.out.println("\nPizza.Pizza added successfully!");
    }

    // 4. Topping Category Menu
    private void selectToppingCategory(Pizza pizza) {

        while (true) {

            System.out.println("\n===== SELECT TOPPINGS =====");

            String[] categories = {
                    "Meat Toppings 🥩🥩🥩",
                    "Cheese Toppings 🧀🧀🧀",
                    "Regular Toppings ®️®️®️"
            };

            displayOptions(categories);

            System.out.println("0) Done Selecting Toppings");

            int choice = readChoice(
                    "Select category: ", 0, categories.length);

            switch (choice) {

                case 1:
                    selectMeatToppings(pizza);
                    break;

                case 2:
                    selectCheeseToppings(pizza);
                    break;

                case 3:
                    selectRegularToppings(pizza);
                    break;

                case 0:
                    return;
            }
        }
    }

    // 5. Meat Toppings
    private void selectMeatToppings(Pizza pizza) {

        String[] meats = {
                "Pepperoni 🍕🍕🍕",
                "Sausage 🌭🌭",
                "Ham 🐹🐹🐹",
                "Bacon 🥓🥓🥓",
                "Chicken🐔🐔🐔",
                "Meatball 🧆🧆🧆"
        };

        selectToppings(
                pizza,
                "Meat Toppings🥩🥩🥩",
                meats,
                MeatTopping::new
        );
    }

    // 6. Cheese Toppings
    private void selectCheeseToppings(Pizza pizza) {

        String[] cheeses = {
                " Mozzarella🧀🧀🧀",
                " Parmesan 🧀🧀🧀",
                "Ricotta🥛 🥛 🥛 ",
                " Goat Cheese🐐🐐🐐",
                "Feta🧀 🧀🧀  "
        };

        selectToppings(
                pizza,
                "Cheese Toppings🧀🧀🧀   ",
                cheeses,
                CheeseTopping::new
        );
    }

    // 7. Regular Toppings
    private void selectRegularToppings(Pizza pizza) {

        String[] toppings = {
                "Onions 🧅🧅🧅",
                "Mushrooms 🍄🍄🍄",
                "Bell Peppers 🫑🫑🫑",
                "Olives 🫒🫒🫒",
                "Tomatoes 🍅🍅🍅",
                "Spinach 🥬🥬🥬",
                "Basil 🌿🌿🌿",
                "Pineapple 🍍🍍🍍",
                "Anchovies 🐟🐟🐟"
        };

        selectToppings(
                pizza, "Regular Toppings (Free)",
                toppings,
                RegularTopping::new
        );
    }
    // 8. Generic Topping Selection Method
    private <T extends PizzaTopping> void selectToppings(
            Pizza pizza,
            String title,
            String[] options,
            BiFunction<String, Boolean, T> factory) {

        System.out.println("\n===== " + title + " =====");

        displayOptions(options);

        System.out.println("0) Back to Topping Categories");

        while (true) {

            System.out.print("Select toppings (e.g., 1,3,5): ");

            String input = scanner.nextLine().trim();

            if (input.equals("0")) {
                return;
            }

            try {
                List<Integer> choices = Arrays.stream(input.split(",", -1))
                        .map(String::trim)
                        .map(Integer::parseInt)
                        .distinct()
                        .collect(Collectors.toList());

                boolean valid = choices.stream()
                        .allMatch(choice ->
                                choice >= 1 && choice <= options.length);

                if (!valid) {
                    System.out.println("Invalid choice. Try again.");
                    continue;
                }

                choices.forEach(choice -> {

                    String name = options[choice - 1];

                    boolean extra = readYesNo(
                            "Would you like extra " + name + "? (Y/N): ");

                    T topping = factory.apply(name, extra);

                    pizza.addTopping(topping);

                    System.out.println(topping + " added successfully!");
                });

                System.out.println("Selected toppings: "
                        + pizza.displayToppings());

                System.out.printf(
                        "Current pizza price: $%.2f%n",
                        pizza.getPrice());

                return;

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Try again.");
            }
        }
    }

    // 9. Select Sauces
    private void selectSauces(Pizza pizza) {

        String[] sauces = {
                "Marinara 🍅🍅🍅",
                "Alfredo 🥛🥛🥛",
                "Pesto 🌿🌿🌿",
                "BBQ 🍖🍖🍖",
                "Buffalo 🌶️🌶️🌶️",
                "Olive Oil 🫒🫒🫒"
        };

        selectFreeOptions(
                "SELECT SAUCES (FREE)",
                sauces,
                pizza::addSauce
        );
    }

    // 10. Select Sides
    private void selectSides(Pizza pizza) {

        String[] sides = {
                "Red Pepper🌶️🌶️",
                "Parmesan🧀🧀"
        };

        selectFreeOptions(
                "SELECT SIDES (FREE)",
                sides,
                pizza::addSide
        );
    }

    // 11. Generic Reusable Method for Sauces and Sides
    private <T> void selectFreeOptions(
            String title,
            T[] options,
            Consumer<T> action) {

        while (true) {

            System.out.println("\n===== " + title + " =====");

            displayOptions(options);

            System.out.println("0) Done");

            int choice = readChoice(
                    "Select option: ", 0, options.length);

            if (choice == 0) {
                return;
            }

            T selected = options[choice - 1];

            // Consumer executes the appropriate action
            action.accept(selected);

            System.out.println(
                    selected + " added successfully!");
        }
    }

    // 12. Add Drink.Drink Screen
    private void addDrink() {
            System.out.println("\n===== ADD DRINK =====");

            String[] sizes = {
                    "Small",
                    "Medium",
                    "Large"
            };

            String[] drinkOptions = {
                    "Small  - $2.00",
                    "Medium - $2.50",
                    "Large  - $3.00"
            };

            displayOptions(drinkOptions);

            int choice = readChoice(
                    "Select size: ", 1, sizes.length);

            String size = sizes[choice - 1];

            // Available drink flavors
            ArrayList<String> flavors = new ArrayList<>();

        flavors.add("🔴 Coca-Cola");
        flavors.add("🟢🍋 Sprite");
        flavors.add("🟠🍊 Fanta");
        flavors.add("🔴⚪🔵 Pepsi");
        flavors.add("🟤 Dr Pepper");
        flavors.add("🍋 Lemonade");
        flavors.add("🍊 Orange Juice");
            System.out.println("\n===== DRINK FLAVORS =====");

            // Display flavors using streams
            IntStream.range(0, flavors.size())
                    .forEach(i -> System.out.println(
                            (i + 1) + ") " + flavors.get(i)));

            int flavorChoice = readChoice(
                    "Select flavor: ", 1, flavors.size());

            String flavor = flavors.get(flavorChoice - 1);

            boolean ice = readYesNo(
                    "Would you like ice in your drink? (Y/N): ");

            // Polymorphism
            Product drink = new Drink(size, flavor, ice);

            order.addProduct(drink);

            System.out.println("\n" + size + " " + flavor
                    + " added successfully!");
        }

    // 13. Add Garlic Knots Screen
    private void addGarlicKnots() {

        System.out.println("\n===== GARLIC KNOTS 🧄🧄=====");

        System.out.println("Price: $1.50 each");

        int quantity = readChoice(
                "Enter quantity: ", 1, Integer.MAX_VALUE);

        // Polymorphism
        Product garlicKnots = new GarlicKnots(quantity);

        order.addProduct(garlicKnots);

        System.out.println(
                "\nGarlic knots added successfully!");
    }

    // 14. Add Signature Pizza.Pizza Screen
    private void addSignaturePizza() {

        System.out.println("\n===== SIGNATURE PIZZAS =====");

        // Generics and Supplier functional interface
        List<Supplier<Pizza>> pizzaFactories = Arrays.asList(
                Margherita::new,
                Veggie::new
        );

        // Streams and method references
        List<Pizza> signaturePizzas = pizzaFactories.stream()
                .map(Supplier::get)
                .collect(Collectors.toList());

        // Generic method and Lambda expression
        displayOptions(
                signaturePizzas,
                pizza -> String.format(
                        "%s - $%.2f",
                        pizza.getClass().getSimpleName(),
                        pizza.getPrice())
        );

        System.out.println("0) Back to Pizza.Order Screen");

        int choice = readChoice(
                "Select pizza: ", 0, signaturePizzas.size());

        if (choice == 0) {
            return;
        }

        // Polymorphism
        Pizza pizza = signaturePizzas.get(choice - 1);

        System.out.println("\n===== SELECTED PIZZA =====");

        System.out.println(pizza);

        boolean customize = readYesNo(
                "Would you like to customize your pizza? (Y/N): ");

        if (customize) {
            customizeSignaturePizza(pizza);
        }

        order.addProduct(pizza);

        System.out.println(
                "\nSignature pizza added successfully!");
    }

    // 15. Customize Signature Pizza.Pizza
    private void customizeSignaturePizza(Pizza pizza) {

        while (true) {

            System.out.println(
                    "\n===== CUSTOMIZE SIGNATURE PIZZA =====");

            System.out.println(pizza);

            String[] options = {
                    "Add Toppings",
                    "Remove Toppings"
            };

            displayOptions(options);

            System.out.println("0) Done Customizing");

            int choice = readChoice(
                    "Select option: ", 0, options.length);

            switch (choice) {

                case 1:
                    selectToppingCategory(pizza);
                    break;

                case 2:
                    removeToppings(pizza);
                    break;

                case 0:
                    return;
            }
        }
    }

    // 16. Remove Signature Pizza.Pizza Toppings
    private void removeToppings(Pizza pizza) {

        while (true) {

            System.out.println("\n===== REMOVE TOPPINGS =====");

            List<PizzaTopping> toppings = pizza.getToppings();

            if (toppings.isEmpty()) {

                System.out.println("No toppings to remove.");

                return;
            }

            // Generic method and method reference
            displayOptions(
                    toppings,
                    PizzaTopping::toString
            );

            System.out.println("0) Done Removing Toppings");

            int choice = readChoice(
                    "Select topping to remove: ",
                    0,
                    toppings.size());

            if (choice == 0) {
                return;
            }

            PizzaTopping topping = toppings.get(choice - 1);

            pizza.removeTopping(topping);

            System.out.println(
                    topping + " removed successfully!");

            System.out.printf(
                    "Updated pizza price: $%.2f%n",
                    pizza.getPrice());
        }
    }

    // 17. Checkout Screen
    private boolean checkout() {

        if (order.isEmpty()) {

            System.out.println("Your order is empty!");

            return false;
        }

        System.out.println(YELLOW +
                "\n===== 💳 CHECKOUT =====" + RESET);

        displayShoppingCart();
        selectOrderType();
        selectPaymentMethod();
        System.out.println(CYAN+"1) Confirm Pizza.Order👍👍👍"+RESET);
        System.out.println(RED+"0) Cancel Pizza.Order 👎👎👎"+RESET);

        int choice = readChoice("Select option: ", 0, 1);

        if (choice == 1) {

            // Process cash payment
            if ("💵 Cash".equals(order.getPaymentMethod())) {
                processCashPayment();
            }

            if (receiptFileManager.saveReceipt(order)) {

                System.out.println("Pizza.Order confirmed!");

                System.out.println(
                        "Thank you for choosing Axum-Slice Pizza.Pizza!");

                return true;
            }

            System.out.println(
                    "Unable to save receipt. Try again.");

            return false;

        } else {

            order.cancelOrder();

            System.out.println("Pizza.Order cancelled.");

            return true;
        }
    }

    // 18. Generic Method to Display Arrays
    private <T> void displayOptions(T[] options) {

        IntStream.range(0, options.length)
                .forEach(i -> System.out.println(
                        (i + 1) + ") " + options[i]));
    }

    // 19. Generic Method to Display Lists
    private <T> void displayOptions(
            List<T> options,
            Function<T, String> formatter) {

        IntStream.range(0, options.size())
                .mapToObj(i -> (i + 1) + ") "
                        + formatter.apply(options.get(i)))
                .forEach(System.out::println);
    }

    // 20. Validate User Input
    private int readChoice(
            String message, int min, int max) {

        while (true) {

            System.out.print(message);

            try {

                int choice = Integer.parseInt(
                        scanner.nextLine().trim());

                if (choice >= min && choice <= max) {

                    return choice;
                }

                System.out.println(
                        "Invalid choice. Try again.");

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid input. Please enter a valid number.");
            }
        }
    }

    // 21. Read Yes or No
    private boolean readYesNo(String message) {

        while (true) {

            System.out.print(message);

            String answer = scanner.nextLine().trim();

            if (answer.equalsIgnoreCase("Y")) {

                return true;
            }

            if (answer.equalsIgnoreCase("N")) {

                return false;
            }

            System.out.println(
                    "Invalid input. Please enter Y or N.");
        }
    }
    private void displayShoppingCart() {

        System.out.println(YELLOW +
                "\n══════════════════════════════════════════");
        System.out.println("          🛒 YOUR SHOPPING CART");
        System.out.println("══════════════════════════════════════════"
                + RESET);

        // 1. Table headings

        System.out.println("──────────────────────────────────────────");

        order.getProducts().forEach(product -> {

            String name = product.getClass().getSimpleName();
            int quantity = 1;

            if (product instanceof Drink) {
                name = "🥤 " + ((Drink) product).getFlavor();
            } else if (product instanceof Pizza) {
                name = "🍕 " + name;

            } else if (product instanceof GarlicKnots) {
                name = "🥖 Garlic Knots";
                quantity = ((GarlicKnots) product).getQuantity();
            }

            // 2. Pizza.Product name, quantity and price
            System.out.printf("%-25s %5d %10s%n",
                    name,
                    quantity,
                    String.format("$%.2f", product.getPrice()));
        });

        System.out.println("──────────────────────────────────────────");
        System.out.printf("%-30s %12s%n",
                "Subtotal:", String.format("$%.2f", order.getTotalPrice()));

        System.out.printf("%-30s %12s%n",
                "Tax (10%):", String.format("$%.2f", order.getTax()));

        System.out.println("──────────────────────────────────────────");

        System.out.printf("%-30s %12s%n",
                "ORDER TOTAL:", String.format("$%.2f", order.getTotalWithTax()));

        System.out.println("══════════════════════════════════════════");
    }
    private void selectOrderType() {

        System.out.println(CYAN +
                "\n===== ORDER TYPE =====" + RESET);

        ArrayList<String> options = new ArrayList<>();

        options.add("🍽️ For Here");
        options.add("🥡 To Go");

        IntStream.range(0, options.size())
                .forEach(i -> System.out.println(
                        (i + 1) + ") " + options.get(i)));

        int choice = readChoice(
                "Select order type: ", 1, options.size());

        order.setOrderType(options.get(choice - 1));

    }
    private void selectPaymentMethod() {

        System.out.println(CYAN +
                "\n===== PAYMENT METHOD =====" + RESET);

        ArrayList<String> options = new ArrayList<>();

        options.add("💵 Cash");
        options.add("💳 Credit Card");
        options.add("💳 Debit Card");
        IntStream.range(0, options.size())
                .forEach(i -> System.out.println(
                        (i + 1) + ") " + options.get(i)));

        int choice = readChoice(
                "Select payment method: ", 1, options.size());

        order.setPaymentMethod(options.get(choice - 1));
    }
    private void processCashPayment() {

        BigDecimal total = order.getTotalWithTax();

        System.out.printf("Amount due: $%.2f%n", total);

        BigDecimal cash = Stream.generate(() -> {

                    System.out.print("Enter cash amount: $");

                    BigDecimal amount = scanner.nextBigDecimal();
                    scanner.nextLine();

                    return amount;
                })
                .filter(amount -> {

                    if (amount.compareTo(total) < 0) {

                        System.out.printf(
                                "Insufficient cash. You need $%.2f more.%n",
                                total.subtract(amount));

                        return false;
                    }

                    return true;
                })
                .findFirst()
                .orElseThrow();

        BigDecimal change = cash.subtract(total);

        System.out.printf("Cash received: $%.2f%n", cash);
        System.out.printf("Change: $%.2f%n", change);
    }
}