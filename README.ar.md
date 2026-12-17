[English](README.md) | **العربية**

<div dir="rtl">

# نظام الحسابات البنكية (Bank Account System)

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)
![OOP](https://img.shields.io/badge/Topic-OOP-purple?style=flat)

نموذج بسيط للحسابات البنكية مبني بالبرمجة الكائنية، ويوضح الوراثة وإعادة تعريف الدوال (Overriding).

## الكلاسات

</div>

```
          Account
        ┌────┴─────┐
SavingsAccount  CheckingAccount
```

<div dir="rtl">

| الكلاس | القاعدة |
|---|---|
| `Account` | الحساب الأساسي: الرقم، والرصيد، وتاريخ الإنشاء، والإيداع والسحب |
| `SavingsAccount` | حساب توفير، ما ينزل تحت الصفر. أي سحب أكبر من الرصيد ينرفض |
| `CheckingAccount` | حساب جاري، يقدر ينزل تحت الصفر، بس لحد السحب على المكشوف المسموح |
| `BankDemo` | ينشئ حساب من كل نوع ويجربه |

## المهارات المستخدمة
- الكلاسات والكائنات والـ Constructors، ومنها أكثر من Constructor لنفس الكلاس
- التغليف (Encapsulation) بحقول `private` ودوال get وset
- **الوراثة** باستخدام `extends` و`super`
- **إعادة تعريف الدوال** (Overriding) للدالتين `withdraw` و`toString`

## هيكل المشروع
```
bank-account-system/
├── src/
│   ├── Account.java          # الكلاس الأب
│   ├── SavingsAccount.java   # حساب التوفير
│   ├── CheckingAccount.java  # الحساب الجاري
│   └── BankDemo.java         # البرنامج الرئيسي
└── docs/
    ├── WALKTHROUGH.md
    └── WALKTHROUGH.ar.md
```

## طريقة التشغيل
```bash
javac src/*.java
java -cp src BankDemo
```

## شرح الكود
تلقى الشرح خطوة خطوة في **[docs/WALKTHROUGH.ar.md](docs/WALKTHROUGH.ar.md)**.

---
*عمل جامعي، نظم المعلومات، جامعة طيبة.*

</div>
