import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static FinanceManager manager = new FinanceManager();

    public static void main(String[] args) {

        System.out.println("Personal Finance Tracker");
        System.out.println("------------------------");

        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addIncomeMenu();
                    break;

                case 2:
                    addExpenseMenu();
                    break;

                case 3:
                    manager.showAllTransactions();
                    break;

                case 4:
                    manager.showBalance();
                    break;

                case 5:
                    monthlyReportMenu();
                    break;

                case 6:
                    manager.showCategorySummary();
                    break;

                case 7:
                    exportMenu();
                    break;

                case 8:
                    System.out.println("Thank you for using Finance Tracker. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Enter 1 to 8.");
            }
        }

        scanner.close();
    }

    static void printMenu() {
        System.out.println("\n----- MAIN MENU -----");
        System.out.println("1. Add Income");
        System.out.println("2. Add Expense");
        System.out.println("3. View All Transactions");
        System.out.println("4. Check Balance");
        System.out.println("5. Monthly Report");
        System.out.println("6. Category Summary");
        System.out.println("7. Export to CSV");
        System.out.println("8. Exit");
    }

    static void addIncomeMenu() {
        System.out.println("\n--- Add Income ---");

        double amount = readDouble("Enter amount (Rs): ");

        System.out.println("1. Salary  2. Freelance  3. Business  4. Investment  5. Other");
        int catChoice = readInt("Choose category: ");
        String category = getCategoryName(catChoice, true);

        System.out.print("Enter description: ");
        String description = scanner.nextLine().trim();

        LocalDate date = readDate("Enter date (YYYY-MM-DD) or press Enter: ");

        manager.addTransaction("Income", amount, category, description, date);
    }

    static void addExpenseMenu() {
        System.out.println("\n--- Add Expense ---");

        double amount = readDouble("Enter amount (Rs): ");

        System.out.println("1. Food  2. Rent  3. Transport  4. Shopping  5. Bills  6. Other");
        int catChoice = readInt("Choose category: ");
        String category = getCategoryName(catChoice, false);

        System.out.print("Enter description: ");
        String description = scanner.nextLine().trim();

        LocalDate date = readDate("Enter date (YYYY-MM-DD) or press Enter: ");

        manager.addTransaction("Expense", amount, category, description, date);
    }

    static void monthlyReportMenu() {
        System.out.println("\n--- Monthly Report ---");

        int month = readInt("Enter month (1-12): ");
        int year  = readInt("Enter year: ");

        if (month < 1 || month > 12) {
            System.out.println("Invalid month.");
            return;
        }

        manager.showMonthlyReport(month, year);
    }

    static void exportMenu() {
        if (manager.getTransactionCount() == 0) {
            System.out.println("No data to export.");
            return;
        }

        System.out.print("Enter filename: ");
        String filename = scanner.nextLine().trim();

        if (!filename.endsWith(".csv")) {
            filename += ".csv";
        }

        manager.exportToCSV(filename);
    }

    static String getCategoryName(int choice, boolean isIncome) {
        if (isIncome) {
            switch (choice) {
                case 1: return "Salary";
                case 2: return "Freelance";
                case 3: return "Business";
                case 4: return "Investment";
                default: return "Other";
            }
        } else {
            switch (choice) {
                case 1: return "Food";
                case 2: return "Rent";
                case 3: return "Transport";
                case 4: return "Shopping";
                case 5: return "Bills";
                default: return "Other";
            }
        }
    }

    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Enter valid number.");
            }
        }
    }

    static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (value > 0) return value;
                System.out.println("Amount must be > 0");
            } catch (Exception e) {
                System.out.println("Enter valid amount.");
            }
        }
    }

    static LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) return LocalDate.now();

            try {
                return LocalDate.parse(input);
            } catch (DateTimeParseException e) {
                System.out.println("Use format YYYY-MM-DD");
            }
        }
    }
}