public class Transaction {
    private int amount;
    private String type;
    private Category category;
    public Transaction(int amount,String type,Category category){
        this.amount=amount;
        this.type=type;
        this.category=category;
    }
    public enum Category {
        ЕДА, ТРАНСПОРТ, РАЗВЛЕЧЕНИЯ, ЗДОРОВЬЕ, ПРОДУКТЫ, ОДЕЖДА, ДРУГОЕ
    }
    @Override
    public String toString() {
        return type + ": " + amount + (category != null ? " [" + category + "]" : "");
    }
    // Геттеры для отмены операции (undo)
    public int getAmount() {return amount; }
    public String getType() {return type; }
    public Category getCategory() {return category;}
}





