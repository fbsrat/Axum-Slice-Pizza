import Pizza.PizzaLoadingScreen;
import Pizza.pizzaUserInterface;

import javax.swing.*;
public class Main {
        public static void main(String[] args)
    throws InterruptedException {

                // Display pizza loading animation
                SwingUtilities.invokeLater(() -> {

                    PizzaLoadingScreen loading =
                            new PizzaLoadingScreen();

                    loading.showLoadingScreen();
                });

                // Wait for the animation
                Thread.sleep(5500);
            pizzaUserInterface ui = new pizzaUserInterface();

            ui.displayHomeScreen();
        }
    }


