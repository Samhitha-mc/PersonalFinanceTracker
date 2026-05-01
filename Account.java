import java.util.*;
import java.io.*;

class Account {

    double balance = 0;
    List<Transaction> list = new ArrayList<>();

    // Add transaction
    void add(Transaction t) {
        t.apply(this);
        list.add(t);
    }

    // Get balance
    double getBalance() {
        return balance;
    }

    // Get all transactions
    List<Transaction> getAll() {
        return list;
    }

    // 🔹 SAVE DATA TO FILE
    void saveToFile() {
        try {
            FileWriter fw = new FileWriter("data.txt");

            for (Transaction t : list) {

                String type;

                if (t instanceof IncomeEntry) {
                    type = "income";
                } else {
                    type = "expense";
                }

                // format: type,category,amount
                fw.write(type + "," + t.getCategory() + "," + t.getAmount() + "\n");
            }

            fw.close();
            System.out.println("Data saved successfully.");

        } catch (Exception e) {
            System.out.println("Error saving data");
        }
    }

    // 🔹 LOAD DATA FROM FILE
    void loadFromFile() {
        try {
            File file = new File("data.txt");

            // if file doesn't exist, skip
            if (!file.exists()) return;

            Scanner sc = new Scanner(file);

            while (sc.hasNextLine()) {

                String line = sc.nextLine();
                String[] parts = line.split(",");

                String type = parts[0];
                String category = parts[1];
                double amount = Double.parseDouble(parts[2]);

                if (type.equals("income")) {
                    add(new IncomeEntry(amount, category, "old"));
                } else {
                    add(new ExpenseEntry(amount, category, "old"));
                }
            }

            sc.close();

        } catch (Exception e) {
            System.out.println("Error loading data");
        }
    }
}