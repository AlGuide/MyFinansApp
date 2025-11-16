import java.math.BigDecimal;

public class Expense extends Transaction {
    public Expense(Long userId, Long categoryId, BigDecimal amount) {
        super(userId, categoryId, amount);
    }

    @Override
    public void process(User user) {
        // Вычитаем сумму из баланса пользователя
        user.setBalance(user.getBalance().subtract(this.getAmount()));
    }
}