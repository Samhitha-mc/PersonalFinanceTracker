import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Account acc = new Account();
        acc.loadFromFile(); 
        Report r = new Report();

        while (true) {

            System.out.println("\n1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. Show Report");
            System.out.println("4. Exit");

            int ch = sc.nextInt();

            if (ch == 1) {

                System.out.print("Amount: ");
                double amt = sc.nextDouble();

                if (amt <= 0) {
                    System.out.println("Invalid amount");
                    continue;
                }

                System.out.print("Category: ");
                String cat = sc.next();

                acc.add(new IncomeEntry(amt, cat, "today"));

                System.out.println("Added. Balance: " + acc.getBalance());

            } else if (ch == 2) {

                System.out.print("Amount: ");
                double amt = sc.nextDouble();

                if (amt <= 0) {
                    System.out.println("Invalid amount");
                    continue;
                }

                System.out.print("Category: ");
                String cat = sc.next();

                if (acc.getBalance() < amt) {
                    System.out.println("Not enough balance! Transaction denied.");
                } 
                else {
                 acc.add(new ExpenseEntry(amt, cat, "today"));
                System.out.println("Balance: " + acc.getBalance());
                }

            } else if (ch == 3) {

                r.show(acc);

            } else if (ch == 4) {
                    acc.saveToFile();   
                    System.out.println("Bye...");
                    break;
            } else {
                System.out.println("Wrong choice");
            }
        }
    }
}