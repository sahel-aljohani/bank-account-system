**English** | [العربية](WALKTHROUGH.ar.md)

# Code Walkthrough — Bank Account System

The project has four files, one per class. This walkthrough goes class by class, then follows `BankDemo` line by line.

---

## 1. `Account` — the base class
### Fields
```java
private int id = 0;
private double balance = 0;
private Date dateCreated;
```
All fields are **`private`**: other classes cannot change them directly, only through methods. This is **encapsulation**. `Date` records when the account was created.

### Two constructors
```java
public Account(){
    this.dateCreated = new Date();
}

public Account(int id, double initialBalance){
    this.id = id;
    this.balance = initialBalance;
    this.dateCreated = new Date();
}
```
Two constructors with different parameters (**constructor overloading**):
- `new Account()` → an empty account with ID 0 and balance 0
- `new Account(1001, 500)` → an account with an ID and a starting balance

Both save the current date with `new Date()`.

### Getters and setters
```java
public int getId(){ return this.id; }
public void setId(int id){ this.id = id; }
public double getBalance(){ return this.balance; }
public void setBalance(double balance){ this.balance = balance; }
public Date getDateCreated(){ return this.dateCreated; }
```
The only way for other classes to read or change the private fields. There is no setter for `dateCreated`, so the creation date cannot be changed.

### Deposit and withdraw
```java
public void withdraw(double takeMoney){
    this.balance = this.balance - takeMoney;
}

public void deposit(double addMoney){
    this.balance = this.balance + addMoney;
}
```
The base `withdraw` has **no check** — it always subtracts. The subclasses add their own rules on top of it.

### `toString`
```java
@Override
public String toString() {
    return "This is an account";
}
```
`toString` comes from Java's `Object` class. `System.out.println(account)` calls it automatically. Here it is overridden to return a short description.

---

## 2. `SavingsAccount` — cannot go below zero
```java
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
```
- **`extends Account`** — gets every field and method of `Account`.
- **`super(id, initialBalance)`** — calls the parent's constructor to set the ID and balance.
- **Overriding `withdraw`** — first checks the rule; if the amount is too big it refuses, otherwise it calls **`super.withdraw(amount)`** to reuse the parent's subtraction instead of writing it again.
- `getBalance()` is used because `balance` is private in `Account`, so the subclass cannot read it directly.

```java
@Override
public String toString() {
    return "Savings Account - ID: " + getId() + ", Balance: $" + getBalance();
}
```
A more detailed description than the parent's.

---

## 3. `CheckingAccount` — limited overdraft
```java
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
```
- Adds a **new field**, `overdraftLimit`, that the parent does not have. A subclass can extend the parent with extra data.
- The rule: you can withdraw up to `balance + overdraftLimit`.

---

## 4. `BankDemo` — line by line
```java
Account acc = new Account(1001, 500);
SavingsAccount savings = new SavingsAccount(2001, 1000);
CheckingAccount checking = new CheckingAccount(3001, 500, 200);
```
| Account | Starting balance | Rule |
|---|---|---|
| `acc` | 500 | none |
| `savings` | 1000 | no overdraft |
| `checking` | 500 | overdraft up to 200 |

```java
acc.deposit(200);
```
500 + 200 = **700**.

```java
savings.withdraw(1100);
```
1100 > 1000 → **denied**. The balance stays **1000** and the message is printed.

```java
checking.withdraw(600);
```
600 ≤ 500 + 200 = 700 → **allowed**. The balance becomes 500 − 600 = **−100**.

```java
System.out.println(acc);
System.out.println(savings);
System.out.println(checking);
```
Each line calls the `toString` of the **object's real class** — this is polymorphism:
```
This is an account
Savings Account - ID: 2001, Balance: $1000.0
Checking Account - ID: 3001, Balance: $-100.0, Overdraft Limit: $200.0
```
`acc` uses the base `toString`, so its 700 balance is not shown — only the short description.

---

## 5. Summary of OOP ideas
| Idea | Where |
|---|---|
| Encapsulation | `private` fields + getters/setters in `Account` |
| Constructor overloading | Two `Account` constructors |
| Inheritance | `SavingsAccount` and `CheckingAccount` extend `Account` |
| `super` | Calling the parent's constructor and `withdraw` |
| Overriding | `withdraw` and `toString` in each subclass |
| Polymorphism | `println` runs the right `toString` for each object |
