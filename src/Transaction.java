import java.math.BigDecimal;
import java.time.LocalDateTime;

public abstract class Transaction {
    private Long id;
    private Long userId;
    private Long categoryId;
    private BigDecimal amount;
    private LocalDateTime timestamp;

    public Transaction(Long userId, Long categoryId, BigDecimal amount) {
        this.userId = userId;
        this.categoryId = categoryId;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }

    // Абстрактный метод для обработки транзакции (обновление баланса)
    public abstract void process(User user);

    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Long getCategoryId() {
        return categoryId;
    }

}