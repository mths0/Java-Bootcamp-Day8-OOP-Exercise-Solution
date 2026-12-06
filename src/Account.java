public class Account {

    private String id;
    private String name;
    private int balance = 0;

    public Account() {

    }

    public Account(String id, String name, int balance) {

        this.id = id;
        this.name = name;
        this.balance = balance;

    }

    public String getId() {
        return id;
    }

    private void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    private void setName(String name) {
        this.name = name;
    }

    public int getBalance() {
        return balance;
    }

    private void setBalance(int balance) {
        this.balance = balance;
    }


    // charge
    public int credit(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount, amount must be positive");
        }

        balance += amount;
        return balance;
    }

    //withdraw
    public int debit(int amount) throws IllegalStateException, IllegalArgumentException {
        if (amount <= 0) {
            throw new IllegalArgumentException("amount must be positive");
        }
        if (balance < amount) {
            throw new IllegalStateException("You don't have enough balance.");
        }
        balance -= amount;
        return balance;

    }

    public int transferTo(Account another, int amount) throws IllegalArgumentException {
        if (another == null) {
            throw new IllegalArgumentException("Account can't be null");
        }

        this.debit(amount);
        another.credit(amount);


        return balance;
    }

    @Override
    public String toString() {
        return "[ id = " + id +
                ", name = " + name +
                ", balance = " + balance +
                "]";
    }


}
