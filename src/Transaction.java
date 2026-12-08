import java.time.LocalDateTime;

public class Transaction {
    private int amount;
    private OperationType type;
    private LocalDateTime createdAt;

    public Transaction(int amount, OperationType type) {
        this.amount = amount;
        this.type = type;
        this.createdAt = LocalDateTime.now();
    }

    public int getAmount() {
        return amount;
    }

    public OperationType getType() {
        return type;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "Transaction: " + type + " " + amount + " at " + createdAt;
    }
}