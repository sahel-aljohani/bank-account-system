[English](WALKTHROUGH.md) | **العربية**

<div dir="rtl">

# شرح الكود: نظام الحسابات البنكية

المشروع فيه أربع ملفات، ملف لكل كلاس. الشرح يمشي كلاس كلاس، وبعدها يتتبع `BankDemo` سطر سطر.

---

## 1. الكلاس الأب `Account`
### الحقول

</div>

```java
private int id = 0;
private double balance = 0;
private Date dateCreated;
```

<div dir="rtl">

كل الحقول **`private`**، يعني الكلاسات الثانية ما تقدر تغيرها مباشرة، لازم تمر عن طريق الدوال. وهذا هو **التغليف** (Encapsulation). و`Date` تحفظ متى انفتح الحساب.

### الـ Constructors

</div>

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

<div dir="rtl">

فيه اثنين Constructor بنفس الاسم والبراميترات مختلفة، وهذا اسمه **Constructor Overloading**:
- `new Account()` ينشئ حساب فاضي، رقمه 0 ورصيده 0.
- `new Account(1001, 500)` ينشئ حساب برقم معين ورصيد بداية.

والاثنين يحفظون تاريخ اليوم باستخدام `new Date()`.

### دوال get وset

</div>

```java
public int getId(){ return this.id; }
public void setId(int id){ this.id = id; }
public double getBalance(){ return this.balance; }
public void setBalance(double balance){ this.balance = balance; }
public Date getDateCreated(){ return this.dateCreated; }
```

<div dir="rtl">

هذي الطريقة الوحيدة اللي تقدر فيها الكلاسات الثانية تقرأ الحقول الخاصة أو تغيرها. ولاحظ إن `dateCreated` ما لها دالة set، فتاريخ الإنشاء ما يتغير.

### الإيداع والسحب

</div>

```java
public void withdraw(double takeMoney){
    this.balance = this.balance - takeMoney;
}

public void deposit(double addMoney){
    this.balance = this.balance + addMoney;
}
```

<div dir="rtl">

دالة `withdraw` في الأب **ما فيها أي تحقق**، تنقص المبلغ على طول. والكلاسات الأبناء هي اللي تضيف قوانينها فوقها.

### الدالة `toString`

</div>

```java
@Override
public String toString() {
    return "This is an account";
}
```

<div dir="rtl">

`toString` أصلها من كلاس `Object` في جافا، و`System.out.println(account)` يستدعيها تلقائياً. وهنا انعاد تعريفها عشان ترجّع وصف قصير.

---

## 2. الكلاس `SavingsAccount`: ما ينزل تحت الصفر

</div>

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

<div dir="rtl">

- **`extends Account`** يعني ياخذ كل حقول ودوال `Account`.
- **`super(id, initialBalance)`** يستدعي الـ Constructor حق الأب عشان يحدد الرقم والرصيد.
- **إعادة تعريف `withdraw`:** يتحقق من القاعدة أول. إذا المبلغ أكبر من الرصيد يرفض، وإذا لا يستدعي **`super.withdraw(amount)`**، يعني يستخدم طريقة الخصم اللي في الأب بدل ما يكتبها من جديد.
- استخدمنا `getBalance()` لأن `balance` خاص (`private`) في `Account`، فالكلاس الابن ما يقدر يقرأه مباشرة.

</div>

```java
@Override
public String toString() {
    return "Savings Account - ID: " + getId() + ", Balance: $" + getBalance();
}
```

<div dir="rtl">

وصف أكثر تفصيل من وصف الأب.

---

## 3. الكلاس `CheckingAccount`: سحب على المكشوف بحد معين

</div>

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

<div dir="rtl">

- يضيف **حقل جديد** اسمه `overdraftLimit`، والأب ما عنده هذا الحقل. يعني الكلاس الابن يقدر يزيد على الأب ببيانات إضافية.
- القاعدة: تقدر تسحب لحد `الرصيد + overdraftLimit`.

---

## 4. الكلاس `BankDemo` سطر سطر

</div>

```java
Account acc = new Account(1001, 500);
SavingsAccount savings = new SavingsAccount(2001, 1000);
CheckingAccount checking = new CheckingAccount(3001, 500, 200);
```

<div dir="rtl">

| الحساب | رصيد البداية | القاعدة |
|---|---|---|
| `acc` | 500 | ما فيه قاعدة |
| `savings` | 1000 | ما يسمح بالسحب على المكشوف |
| `checking` | 500 | يسمح بالسحب على المكشوف لحد 200 |

</div>

```java
acc.deposit(200);
```

<div dir="rtl">

500 + 200 = **700**.

</div>

```java
savings.withdraw(1100);
```

<div dir="rtl">

1100 أكبر من 1000، فالسحب **ينرفض**. الرصيد يظل **1000** وتنطبع رسالة الرفض.

</div>

```java
checking.withdraw(600);
```

<div dir="rtl">

600 أقل من أو يساوي 500 + 200 = 700، فالسحب **ينقبل**. والرصيد يصير 500 − 600 = **−100**.

</div>

```java
System.out.println(acc);
System.out.println(savings);
System.out.println(checking);
```

<div dir="rtl">

كل سطر يستدعي `toString` حق **الكلاس الحقيقي للكائن**، وهذا تعدد الأشكال:

</div>

```
This is an account
Savings Account - ID: 2001, Balance: $1000.0
Checking Account - ID: 3001, Balance: $-100.0, Overdraft Limit: $200.0
```

<div dir="rtl">

لاحظ إن `acc` يستخدم `toString` حق الأب، فرصيده 700 ما يطلع، يطلع الوصف القصير بس.

---

## 5. ملخص مفاهيم البرمجة الكائنية

| المفهوم | وينه في الكود |
|---|---|
| التغليف | حقول `private` مع دوال get وset في `Account` |
| أكثر من Constructor | اثنين Constructor في `Account` |
| الوراثة | `SavingsAccount` و`CheckingAccount` يورثون من `Account` |
| `super` | استدعاء Constructor الأب ودالة `withdraw` حقته |
| إعادة التعريف (Overriding) | `withdraw` و`toString` في كل كلاس ابن |
| تعدد الأشكال | `println` يشغّل `toString` الصح لكل كائن |

</div>
