// Checking account: can go below zero up to the overdraft limit
class CheckingAccount extends Account {
    private double overdraftLimit;

    public CheckingAccount(int id, double initialBalance, double overdraftLimit) {
        super(id, initialBalance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > getBalance() + overdraftLimit) {
            System.out.println("Withdrawal denied: Overdraft limit exceeded in Checking Account.");
        } else {
            super.withdraw(amount);
        }
    }

    @Override
    public String toString() {
        return "Checking Account - ID: " + getId() + ", Balance: $" + getBalance() + ", Overdraft Limit: $" + overdraftLimit;
    }
}
