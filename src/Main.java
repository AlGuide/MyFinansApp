//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.math.BigDecimal;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        FinanceManager manager = new FinanceManager();
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Система управления финансами (Консольный режим) ---");

        // Основной цикл меню
        while (true) {
            System.out.println("\nВыберите действие:");
            System.out.println("1. Зарегистрировать нового пользователя");
            System.out.println("2. Добавить новую категорию (Доход/Расход)");
            System.out.println("3. Добавить новую транзакцию (Доход/Расход)");
            System.out.println("4. Показать всех пользователей и их балансы");
            System.out.println("5. Выйти");
            System.out.print("Введите номер опции: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    registerUserManually(manager, scanner);
                    break;
                case "2":
                    addCategoriesManually(manager, scanner);
                    break;
                case "3":
                    addTransactionManually(manager, scanner);
                    break;
                case "4":
                    showAllUsers(manager);
                    break;
                case "5":
                    System.out.println("Выход из программы.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Неверный ввод, попробуйте снова.");
            }
        }
    }

    // --- Вспомогательные методы для ручного ввода ---

    private static void registerUserManually(FinanceManager manager, Scanner scanner) {
        System.out.println("\n--- Регистрация пользователя ---");
        System.out.print("Введите имя пользователя: ");
        String name = scanner.nextLine();
        System.out.print("Введите email: ");
        String email = scanner.nextLine();
        System.out.print("Введите пароль (хэш): ");
        String passwordHash = scanner.nextLine();

        manager.registerUser(name, email, passwordHash);
    }

    private static void addCategoriesManually(FinanceManager manager, Scanner scanner) {
        System.out.println("\n--- Добавление категории ---");
        System.out.print("Введите название категории (например, Продукты): ");
        String name = scanner.nextLine();
        System.out.print("Введите тип категории (Income/Expense): ");
        String type = scanner.nextLine();

        if (!type.equalsIgnoreCase("Income") && !type.equalsIgnoreCase("Expense")) {
            System.err.println("Ошибка: Неверный тип категории.");
            return;
        }

        manager.addCategory(name, type);
    }

    private static void addTransactionManually(FinanceManager manager, Scanner scanner) {
        System.out.println("\n--- Добавление транзакции ---");

        if (manager.getUsers().isEmpty() || manager.getCategories().isEmpty()) {
            System.out.println("Ошибка: Сначала необходимо добавить пользователей и категории.");
            return;
        }

        showAllUsers(manager);
        System.out.print("Введите ID пользователя: ");
        String userIdInput = scanner.nextLine();
        Long userId;
        try {
            userId = Long.parseLong(userIdInput);
            if (manager.getUsers().stream().noneMatch(u -> u.getId().equals(userId))) {
                System.err.println("Ошибка: Пользователь с таким ID не найден.");
                return;
            }
        } catch (NumberFormatException e) {
            System.err.println("Ошибка: Неверный формат ID пользователя.");
            return;
        }

        System.out.println("Доступные категории:");
        manager.getCategories().forEach(c -> System.out.println("ID: " + c.getId() + ", Name: " + c.getName() + ", Type: " + c.getType()));
        System.out.print("Введите ID категории: ");
        String categoryIdInput = scanner.nextLine();
        Long categoryId;
        Category selectedCat;
        try {
            categoryId = Long.parseLong(categoryIdInput);
            selectedCat = manager.findCategoryById(categoryId);
            if (selectedCat == null) {
                System.err.println("Ошибка: Категория с таким ID не найдена.");
                return;
            }
        } catch (NumberFormatException e) {
            System.err.println("Ошибка: Неверный формат ID категории.");
            return;
        }

        System.out.print("Введите сумму транзакции (например, 150.75): ");
        BigDecimal amount;
        try {
            amount = new BigDecimal(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.err.println("Ошибка: Неверный формат суммы.");
            return;
        }

        Transaction transaction;
        if (selectedCat.getType().equalsIgnoreCase("Income")) {
            transaction = new Income(userId, categoryId, amount);
        } else {
            transaction = new Expense(userId, categoryId, amount);
        }

        manager.addTransaction(transaction);
    }

    private static void showAllUsers(FinanceManager manager) {
        System.out.println("\n--- Список пользователей и балансов ---");
        if (manager.getUsers().isEmpty()) {
            System.out.println("Пользователи не найдены.");
        } else {
            manager.getUsers().forEach(user ->
                    System.out.println("ID: " + user.getId() + ", Имя: " + user.getName() + ", Баланс: " + user.getBalance())
            );
        }
    }
}