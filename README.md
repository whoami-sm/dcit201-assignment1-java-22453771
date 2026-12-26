# DCIT 201 Assignment 1: Object-Oriented Programming Principles in Java

**Name:** Sakibu Mumuni
**Student ID:** 22453771
**Repository:** https://github.com/whoami-sm/dcit201-assignment1-java-22453771

## Project structure

| Folder | Principle | Test program |
|---|---|---|
| `q1-encapsulation/` | Encapsulation (Mobile Money Wallet) | `WalletTest` |
| `q2-inheritance/` | Inheritance (Transport Fares) | `VehicleTest` |
| `q3-polymorphism/` | Polymorphism (Staff Payroll) | `PayrollTest` |
| `q4-abstraction/` | Abstraction (Student Notification Service) | `NotificationTest` |

## How to run each question

Each question compiles and runs on its own. From the top of the repository:

```bash
# Question 1
cd q1-encapsulation && javac *.java && java WalletTest && cd ..

# Question 2
cd q2-inheritance && javac *.java && java VehicleTest && cd ..

# Question 3
cd q3-polymorphism && javac *.java && java PayrollTest && cd ..

# Question 4
cd q4-abstraction && javac *.java && java NotificationTest && cd ..
```

---

## Question 1: Encapsulation

### Output

_To be added after `WalletTest` is written and run._

### Why there is no `setBalance()` and no `getPin()`

_To be added._

---

## Question 2: Inheritance

### Output

_To be added._

### Class hierarchy

_To be added._

### Compiler error when overriding `getRegistrationNumber()` in `Taxi`

_To be added._

---

## Question 3: Polymorphism

### Output

_To be added._

### Compile-time and run-time polymorphism

_To be added._

---

## Question 4: Abstraction

### Output

_To be added._

### Compiler error for `new Notification(...)`

_To be added._

### Why `Notification` is an abstract class and `Schedulable` is an interface

_To be added._

---

## Statement on AI use

I used **Claude** (Anthropic's AI assistant, through Claude Code in the terminal) during this assignment. I used it to explain concepts and Java syntax, and when I asked, it wrote example code in the chat. I studied that code until I understood it and then wrote my own version in my files. Claude did not edit my `.java` files. It kept this README up to date, and I made all commits myself.

### Log of AI use

**Question 1 (Encapsulation)**

- Asked for step-by-step guidance on the `MoMoWallet` constructor. Claude pointed out that `phoneNumber` should be a `String`, not an `int`, because an `int` drops the leading 0. I changed the type myself.
- Asked how to start the balance at 0. Claude explained the choice between `int` and `double` for money fields and why to write the starting value out explicitly.
- Asked what "storing" a value means. Claude explained the difference between a class (the template), an object (one wallet) and a constructor (the code that fills in a new object's fields), and why parameters must be validated before they are copied into fields.
- Asked Claude to write the phone-number validation for the constructor. Claude wrote it in the chat (null check, length of 10, first character `'0'`, all characters digits) and explained each check.
- Asked Claude to explain `Character.isDigit(phoneNumber.charAt(i))`. Claude explained `charAt`, `Character.isDigit` and the `!` inside the loop.
- Asked Claude to write `deposit(double amount)`. Claude wrote it in the chat and explained why it returns `false` instead of throwing an exception.
- Asked Claude to set up the repository folder, the `.gitignore` and this README.
- Started a new session and asked Claude to recover the previous one. Claude summarised where Q1 stood and wrote no code.
