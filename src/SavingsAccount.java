// Savings account: cannot go below zero
class SavingsAccount extends Account {
    public SavingsAccount(int id, double initialBalance) {
        super(id, initialBalance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > getBalance()) {
            System.out.println("Withdrawal denied: Insufficient funds in Savings Account.");
        } else {
            super.withdraw(amount);
        }
    }

    @Override
    public String toString() {
        return "Savings Account - ID: " + getId() + ", Balance: $" + getBalance();
    }
}
