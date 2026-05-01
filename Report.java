import java.util.*;

class Report {

    void show(Account acc) {

        double inc = 0;
        double exp = 0;

        for (Transaction t : acc.getAll()) {
            if (t instanceof IncomeEntry) {
                inc += t.getAmount();
            } else {
                exp += t.getAmount();
            }
        }

        System.out.println("\n--- Report ---");
        System.out.println("Income  : " + inc);
        System.out.println("Expense : " + exp);
        System.out.println("Balance : " + acc.getBalance());

        // category wise
        Map<String, Double> map = new HashMap<>();

        for (Transaction t : acc.getAll()) {
            String c = t.getCategory();
            map.put(c, map.getOrDefault(c, 0.0) + t.getAmount());
        }

        System.out.println("\nCategory:");
        for (String k : map.keySet()) {
            System.out.println(k + " -> " + map.get(k));
        }
    }
}