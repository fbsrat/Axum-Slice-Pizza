package Pizza;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RecieptFileManager {

    public boolean saveReceipt(Order order) {

        File folder = new File("receipts");

        if (!folder.exists()) {
            folder.mkdirs();
        }

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        String fileName =
                LocalDateTime.now().format(formatter) + ".txt";

        File receipt = new File(folder, fileName);

        try {

            // Prevent overwriting an existing receipt
            if (!receipt.createNewFile()) {
                System.out.println("Receipt already exists. Try again.");
                return false;
            }

            try (BufferedWriter writer =
                         new BufferedWriter(new FileWriter(receipt))) {

                writer.write("===== AXUM-SLICE PIZZA =====");
                writer.newLine();

                writer.write("Pizza.Order Date: " + LocalDateTime.now());
                writer.newLine();
                writer.newLine();

                writer.write(order.toString());
                writer.newLine();

                writer.write("Thank you for your purchase!");
            }

            System.out.println("Receipt saved successfully!");
            System.out.println("Receipt: " + receipt.getPath());

            return true;

        } catch (IOException e) {

            System.out.println("Error saving receipt: "
                    + e.getMessage());

            return false;
        }
    }
}