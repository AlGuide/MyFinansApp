import java.math.BigDecimal;

public class Budget {
    private Long id;
    private Long userId;
    private Long categoryId;
    private BigDecimal limitAmount;

    public Budget(Long userId, Long categoryId, BigDecimal limitAmount) {
        this.userId = userId;
        this.categoryId = categoryId;
        this.limitAmount = limitAmount;
    }

    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public Long getCategoryId() { return categoryId; }
    public BigDecimal getLimitAmount() { return limitAmount; }
}