import java.util.List;
import java.util.ArrayList;

class Wallet {
    private String name;
    private int balance;
    private List<Transaction> history;

    public Wallet(String name, int balance) {
        this.name = name;
        this.balance = balance;
        this.history = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    public void addMoney(int amount) {
        if (amount <= 0) {
            System.out.println("Сумма пополнения должна быть больше 0");
            return;
        }
        balance = balance + amount;
        history.add(new Transaction(amount, "Пополнение", null));

    }

    public void spendMoney(int amount, Transaction.Category selectedCategory) {
        if (amount<=0){
            System.out.println("Сумма траты должна быть больше 0");
            return;
        }
        if (balance < amount) {
            System.out.println("Недостаточно средств");
            return;
        }
        balance -= amount;  // упростил
        history.add(new Transaction(amount, "Трата", selectedCategory));
    }

    public void printHistory() {
        System.out.println("История кошелька " + name + ":");
        if (history.isEmpty()){
            System.out.println("История операций пока пуста");
            return;
        }
        for (Transaction record : history) {
            System.out.println(record);
        }
    }

    public void undoLastTransaction(){
        if (history.isEmpty()){
            System.out.println("История пуста");
            return;
        }
        Transaction last = history.remove(history.size() - 1);

        if (last.getType().equals("Трата")) {
            balance += last.getAmount();  // ВОЗВРАЩАЕМ ТРАТУ
            System.out.println("Отменена трата: +" + last.getAmount());
        } else if (last.getType().equals("Пополнение")) {
            if (balance >= last.getAmount()) {  // МОЖНО ОТМЕНИТЬ ТОЛЬКО ЕСЛИ ХВАТАЕТ
                balance -= last.getAmount();
                System.out.println("Отменено пополнение: -" + last.getAmount());
            } else {
                System.out.println("Невозможно отменить пополнение: недостаточно средств.");
                history.add(last); // возвращаем обратно
            }
        }
    }
}

