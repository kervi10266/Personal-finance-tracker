import java.time.LocalDate;

public class Transaction {
    private String type;
    private double amount;
    private String category;
    private String description;
    private LocalDate date;

    public Transaction(String type, double amount, String category, String description, LocalDate date) {
        this.type = type;
        this.amount = amount;
        this.category = category;
        this.description = description;
        this.date = date;
    }

    public String getType() { return type; }
    public double getAmount() { return amount; }
    public String getCategory() { return category; }
    public LocalDate getDate() { return date; }

    public void display() {
        System.out.println(date + " | " + type + " | ₹" + amount + " | " + category + " | " + description);
    }
}