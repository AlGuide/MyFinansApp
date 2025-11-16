
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FinanceManager {
    // Имитация базы данных - используем private для инкапсуляции
    private List<User> users = new ArrayList<>();
    private List<Transaction> transactions = new ArrayList<>();
    private List<Budget> budgets = new ArrayList<>();
    private List<Category> categories = new ArrayList<>();

    // Генераторы ID
    private Long nextUserId = 1L;
    private Long nextBudgetId = 1L;
    private Long nextCategoryId = 1L;
    private Long nextTransactionId = 1L;

    // Метод для поиска пользователя по ID
    private User findUserById(Long userId) {
        return users.stream()
                .filter(u -> u.getId().equals(userId))
                .findFirst()
                .orElse(null);
    }

    // Метод для поиска бюджета по ID
    private Budget findBudgetById(Long budgetId) {
        return budgets.stream()
                .filter(b -> b.getId().equals(budgetId))
                .findFirst()
                .orElse(null);
    }

    // Метод для поиска категории по ID
    public Category findCategoryById(Long categoryId) {
        return categories.stream()
                .filter(c -> c.getId().equals(categoryId))
                .findFirst()
                .orElse(null);
    }

    // Добавляем пользователей
    public void registerUser(String name, String email, String passwordHash) {
        User newUser = new User(name, email, passwordHash);
        newUser.setId(nextUserId++);
        newUser.setBalance(BigDecimal.ZERO); // Инициализация баланса
        users.add(newUser);
        System.out.println("User registered: " + newUser);
    }

    // Добавляем категории
    public void addCategory(String name, String type) {
        Category newCategory = new Category();
        newCategory.setId(nextCategoryId++);
        newCategory.setName(name);
        newCategory.setType(type);
        categories.add(newCategory);
        System.out.println("Category added: " + name + " (" + type + ")");
    }

    // Геттеры
    public List<User> getUsers() {
        return users;
    }

    public List<Category> getCategories() {
        return categories;
    }



    // Добавляем транзакцию с обновлением баланса
    public void addTransaction(Transaction t) {
        User user = findUserById(t.getUserId());
        if (user != null) {
            t.setId(nextTransactionId++);
            t.process(user); // Полиморфный вызов
            transactions.add(t);
            System.out.println("Transaction added: " + t.getClass().getSimpleName() + " of " + t.getAmount());
            System.out.println("User's new balance: " + user.getBalance());
        } else {
            System.err.println("Error: User with ID " + t.getUserId() + " not found.");
        }
    }

    // Расчет общих расходов
    public BigDecimal calculateTotalExpenses(Long userId) {
        return transactions.stream()
                .filter(t -> t instanceof Expense && t.getUserId().equals(userId))
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // Установка бюджета
    public void setBudget(Budget budget) {
        User user = findUserById(budget.getUserId());
        if (user != null) {
            budget.setId(nextBudgetId++);
            budgets.add(budget);
            System.out.println("Budget set for category " + budget.getCategoryId() + ": " + budget.getLimitAmount());
        } else {
            System.err.println("Error: User not found for budget.");
        }
    }
}