package Pizza;

import javax.swing.*;
import java.awt.*;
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

                for (int[] topping : toppings) {
                    g2.fillOval(
                            topping[0], topping[1], 30, 30);
                }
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

