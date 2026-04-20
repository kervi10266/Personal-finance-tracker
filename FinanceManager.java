import java.util.*;
import java.io.*;

public class FinanceManager {
    private ArrayList<Transaction> transactions = new ArrayList<>();

    public void addTransaction(String type, double amount, String category, String description, java.time.LocalDate date) {
        transactions.add(new Transaction(type, amount, category, description, date));
        System.out.println("✅ Transaction added!");
    }

    public void showAllTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        for (Transaction t : transactions) {
            t.display();
        }
    }

    public void showBalance() {
        double balance = 0;

        for (Transaction t : transactions) {
            if (t.getType().equalsIgnoreCase("Income"))
                balance += t.getAmount();
            else
                balance -= t.getAmount();
        }

        System.out.println("Current Balance: ₹" + balance);
    }

    public void showMonthlyReport(int month, int year) {
        double income = 0, expense = 0;

        for (Transaction t : transactions) {
            if (t.getDate().getMonthValue() == month &&
                t.getDate().getYear() == year) {

                if (t.getType().equalsIgnoreCase("Income"))
                    income += t.getAmount();
                else
                    expense += t.getAmount();
            }
        }

        System.out.println("Income: ₹" + income);
        System.out.println("Expense: ₹" + expense);
        System.out.println("Savings: ₹" + (income - expense));
    }

    public void showCategorySummary() {
        HashMap<String, Double> map = new HashMap<>();

        for (Transaction t : transactions) {
            map.put(t.getCategory(),
                map.getOrDefault(t.getCategory(), 0.0) + t.getAmount());
        }

        for (String cat : map.keySet()) {
            System.out.println(cat + " → ₹" + map.get(cat));
        }
    }

    public void exportToCSV(String filename) {
        try {
            FileWriter writer = new FileWriter(filename);

            writer.write("Date,Type,Amount,Category,Description\n");

            for (Transaction t : transactions) {
                writer.write(t.getDate() + "," + t.getType() + "," +
                        t.getAmount() + "," + t.getCategory() + ",-\n");
            }

            writer.close();
            System.out.println("✅ Exported to " + filename);

        } catch (IOException e) {
            System.out.println("Error exporting file.");
        }
    }

    public int getTransactionCount() {
        return transactions.size();
    }
}