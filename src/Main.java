import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Wallet myWallet = new Wallet("Личный", 0); // Создаем кошелек с начальным балансом 0
        while (true){
            System.out.println();
            System.out.println("1. Пополнить кошелек");
            System.out.println("2. Потратить");
            System.out.println("3. Показать баланс");
            System.out.println("4. История операций");
            System.out.println("5. Отменить последнюю операцию");
            System.out.println("0. Выход");
            System.out.print("Выберите пункт: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Выберете пункт от 0-5");
                scanner.nextLine(); // очистить буфер
                continue; // назад в меню
            }
            int choice = scanner.nextInt();
            if (choice < 0 || choice > 5) {
                System.out.println("Выберите пункт от 0-5");
                scanner.nextLine();
                continue;
            }
            switch (choice) {
                case 1:
                    System.out.println("\nНа какую сумму Вы хотите пополнить баланс? \nВведите:");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Введите число!");
                        scanner.nextLine();
                        break;
                    }
                    int amount = scanner.nextInt();
                    scanner.nextLine(); // очистить буфер
                    if (amount <= 0) {
                        System.out.println("Введите положительное число!");
                        break;
                    }
                    myWallet.addMoney(amount);
                    break;

                case 2:
                    System.out.println("\nСколько тратим? Введите сумму:");
                    while (!scanner.hasNextInt()){
                        System.out.println("Введите число!");
                        scanner.nextLine();
                    }
                    int spendAmount=scanner.nextInt();
                    scanner.nextLine();
                    if (spendAmount <= 0) {
                        System.out.println("Сумма должна быть больше 0");
                        break;
                    }
                    System.out.println("Выберете категорию покупки. Доступные категории:");
                    Transaction.Category[] categories = Transaction.Category.values();
                    for (int i = 0; i < categories.length; i++) {
                        System.out.println((i + 1) + ". " + categories[i]);
                    }
                    System.out.print("Выберите номер категории (1-" + categories.length + "): ");
                    while (!scanner.hasNextInt()){
                        System.out.println("Введите число!");
                        scanner.nextLine();
                    }
                    int categoryChoice = scanner.nextInt();
                    scanner.nextLine();
                    if (categoryChoice >= 1 && categoryChoice <= categories.length) {
                        Transaction.Category selectedCategory = categories[categoryChoice - 1];
                        myWallet.spendMoney(spendAmount, selectedCategory); // ОДИН вызов с параметрами
                        System.out.println("Баланс после траты: " + myWallet.getBalance());
                    } else {
                        System.out.println("Неверный номер категории");
                    }
                    break;

                case 3:
                    System.out.println("Текущий баланс: " + myWallet.getBalance());
                    break;
                case 4:
                    myWallet.printHistory();
                    break;
                case 5:
                    System.out.println("\nОтменяем последнюю операцию:");
                    myWallet.undoLastTransaction();
                    System.out.println("Баланс после отмены: " + myWallet.getBalance());
                    break;
                case 0:
                    System.out.println("Пока!");
                    return; // выход из Main
                default:
                    System.out.println("Неверный выбор");
            }
        }
    }
 }
