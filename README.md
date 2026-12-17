**English** | [العربية](README.ar.md)

# Bank Account System

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)
![OOP](https://img.shields.io/badge/Topic-OOP-purple?style=flat)

A small object-oriented model of bank accounts that shows inheritance and method overriding.

## Classes
```
          Account
        ┌────┴─────┐
SavingsAccount  CheckingAccount
```
| Class | Rule |
|---|---|
| `Account` | Base account: ID, balance, creation date, `deposit` and `withdraw` |
| `SavingsAccount` | Cannot go below zero — a withdrawal larger than the balance is refused |
| `CheckingAccount` | Can go below zero, but only up to its overdraft limit |
| `BankDemo` | Creates one account of each type and tests them |

## Skills shown
- Classes, objects and constructors (including constructor overloading)
- Encapsulation with `private` fields and getters/setters
- **Inheritance** with `extends` and `super`
- **Method overriding** of `withdraw` and `toString`

## Project structure
```
bank-account-system/
├── src/
│   ├── Account.java          # base class
│   ├── SavingsAccount.java   # cannot go below zero
│   ├── CheckingAccount.java  # overdraft up to a limit
│   └── BankDemo.java         # main program
└── docs/
    ├── WALKTHROUGH.md
    └── WALKTHROUGH.ar.md
```

## How to run
```bash
javac src/*.java
java -cp src BankDemo
```

## Example output
```
Withdrawal denied: Insufficient funds in Savings Account.
This is an account
Savings Account - ID: 2001, Balance: $1000.0
Checking Account - ID: 3001, Balance: $-100.0, Overdraft Limit: $200.0
```

## Code explanation
Read the step-by-step explanation in **[docs/WALKTHROUGH.md](docs/WALKTHROUGH.md)**.

---
*University coursework — Information Systems, Taibah University.*
