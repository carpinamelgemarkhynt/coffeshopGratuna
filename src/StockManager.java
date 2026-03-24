
import java.util.*;
import java.io.*;

public class StockManager {
    private static final String FILE_NAME = "stock.txt";

    // Load all stock into a HashMap
    public static Map<String, Integer> loadStock() {
        Map<String, Integer> stock = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("=");
                if (parts.length == 2) {
                    stock.put(parts[0].trim(), Integer.parseInt(parts[1].trim()));
                }
            }
        } catch (IOException e) {
            System.out.println("Stock file not found, creating new one.");
        }
        return stock;
    }

    // Save updated stock to file
    public static void saveStock(Map<String, Integer> stock) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (String item : stock.keySet()) {
                bw.write(item + "=" + stock.get(item));
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    
}
