
/*
 * PIZZA LOADING SCREEN - MAIN CONCEPTS

 * 1. Java Swing:
 *    A built-in Java library used to create graphical user interfaces (GUI).

 * 2. JPanel:
 *    A Swing class that provides a drawing area.
 *    I extended JPanel to create my own customized pizza animation.

 * 3. JFrame:
 *    A Swing class that creates the actual window.
 *    JFrame holds my JPanel and displays it on the screen.

 * 4. Graphics and Graphics2D:
 *    Java classes used to draw shapes, text, and colors.
 *    I used Graphics2D to design the pizza and its ingredients.

 * 5. Object-Oriented Programming:
 *    - Inheritance: Extending JPanel to reuse its functionality.
 *    - Polymorphism: Overriding paintComponent() to customize drawing.
 *    - Encapsulation: Keeping animation data in private fields.

 * 6. Functional Programming:
 *    I used streams and lambda expressions to process
 *    pepperoni coordinates and handle timer events.

 * 7. Event-Driven Programming:
 *    I used a Swing Timer to trigger an event every second.
 *    Each event increases the stage and requests a screen update.

 * 8. Animation Logic:
 *    The animation is created by combining conditional statements,
 *    a timer, and repainting the panel.
 *    Each stage adds another ingredient to the pizza.

 * HOW THE OUTPUT IS GENERATED:
 *
 *    JFrame creates the window.
 *    JPanel provides the drawing area.
 *    Graphics2D draws the pizza.
 *    Timer controls the animation.
 *    Conditional statements determine which ingredients appear.
 *    Repainting updates the screen until the animation is complete.
 *

 */





package Pizza;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class PizzaLoadingScreen extends JPanel {
        private int stage = 0;
        private final String[] messages = {
                "Preparing fresh dough...",
                "Adding marinara sauce...",
                "Adding mozzarella...",
                "Adding pepperoni...",
                "Adding fresh basil...",
                "Welcome to Axum-Slice!"
        };

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g;

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            // Background
            g2.setColor(new Color(23, 23, 23));
            g2.fillRect(0, 0, getWidth(), getHeight());

            // Restaurant name
            g2.setColor(Color.ORANGE);
            g2.setFont(new Font("Arial", Font.BOLD, 26));
            g2.drawString("AXUM-SLICE PIZZA", 65, 45);

            // Pizza.Pizza dough
            g2.setColor(new Color(205, 145, 75));
            g2.fillOval(90, 80, 220, 220);

            // Sauce
            if (stage >= 1) {
                g2.setColor(new Color(180, 40, 30));
                g2.fillOval(103, 93, 194, 194);
            }

            // Cheese
            if (stage >= 2) {
                g2.setColor(new Color(255, 215, 100));
                g2.fillOval(110, 100, 180, 180);
            }

            // Pepperoni
            if (stage >= 3) {
                g2.setColor(new Color(170, 35, 30));

                int[][] toppings = {
                        {185, 175},
                        {140, 130},
                        {230, 130},
                        {120, 185},
                        {250, 185},
                        {150, 235},
                        {220, 235}
                };

                Arrays.stream(toppings)
                        .forEach(topping ->
                                g2.fillOval(topping[0], topping[1], 30, 30));
            }

            // Basil
            if (stage >= 4) {
                g2.setColor(new Color(40, 150, 65));

                g2.fillOval(190, 120, 15, 30);
                g2.fillOval(160, 185, 15, 30);
                g2.fillOval(225, 195, 15, 30);
                g2.fillOval(190, 245, 15, 25);
            }

            // Loading message
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Arial", Font.BOLD, 16));
            g2.drawString(messages[stage], 75, 345);

            // Progress bar background
            g2.setColor(Color.DARK_GRAY);
            g2.fillRoundRect(50, 375, 300, 12, 10, 10);

            // Progress bar
            g2.setColor(Color.GREEN);
            g2.fillRoundRect(
                    50, 375, (stage + 1) * 50, 12, 10, 10);
        }

        public void showLoadingScreen() {

            JFrame frame = new JFrame();

            frame.setUndecorated(true);
            frame.setSize(400, 430);
            frame.setLocationRelativeTo(null);
            frame.add(this);
            frame.setVisible(true);

            Timer timer = new Timer(1000, null);

            timer.addActionListener(e -> {

                if (stage < messages.length - 1) {
                    stage++;
                    repaint();
                } else {
                    timer.stop();
                    frame.dispose();
                }
            });

            timer.start();
        }
    }

