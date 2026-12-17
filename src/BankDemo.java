/**
 * Creates one account of each type and tests deposit and withdraw rules.
 */
public class BankDemo {
    public static void main(String[] args) {
        Account acc = new Account(1001, 500);
        SavingsAccount savings = new SavingsAccount(2001, 1000);
        CheckingAccount checking = new CheckingAccount(3001, 500, 200);

        acc.deposit(200);
        // Denied: more than the savings balance
        savings.withdraw(1100);
        // Allowed: 500 balance + 200 overdraft covers 600
        checking.withdraw(600);

        // println calls each class's overridden toString()
        System.out.println(acc);
        System.out.println(savings);
        System.out.println(checking);
    }
}
