import java.math.BigDecimal;

public class Income extends Transaction {
    public Income(Long userId, Long categoryId, BigDecimal amount) {
        super(userId, categoryId, amount);
    }

    @Override
    public void process(User user) {
        // Добавляем сумму к балансу пользователя
        user.setBalance(user.getBalance().add(this.getAmount()));
    }
}
