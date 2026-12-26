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

```
Creating wallets
Owner: Ama Mensah
Phone number: 0241234567
Balance: 0.0
Withdrawn today: 0.0
Transactions: 0

Owner: Kofi Boateng
Phone number: 0509876543
Balance: 0.0
Withdrawn today: 0.0
Transactions: 0


Invalid constructor input
Bad Start: rejected, Phone number must start with 0.
Too Short: rejected, Phone number must be exactly 10 digits.
Letters: rejected, Phone number must contain only digits.
Bad Pin: rejected, The pin must be exactly 4 digits.

Deposits
Ama deposits 8000: true
Ama deposits 0: false
Ama deposits -50: false
Owner: Ama Mensah
Phone number: 0241234567
Balance: 8000.0
Withdrawn today: 0.0
Transactions: 1


Withdrawals
Ama withdraws 1000 with wrong pin: false
Ama withdraws 0: false
Ama withdraws 9000, more than her balance: false
Ama withdraws 3000: true
Ama withdraws 2500, which would pass the daily limit: false
Owner: Ama Mensah
Phone number: 0241234567
Balance: 5000.0
Withdrawn today: 3000.0
Transactions: 2


Transfers
Ama transfers 500 to null: false
Ama transfers 500 to herself: false
Ama transfers 500 to Kofi with wrong pin: false
Ama transfers 1500 to Kofi: true
Ama transfers 600 to Kofi, which would pass the daily limit: false
Owner: Ama Mensah
Phone number: 0241234567
Balance: 3500.0
Withdrawn today: 4500.0
Transactions: 3

Owner: Kofi Boateng
Phone number: 0509876543
Balance: 1500.0
Withdrawn today: 0.0
Transactions: 1


Changing the pin
Kofi changes pin with wrong old pin: false
Kofi changes pin to 33a3: false
Kofi changes pin to 3333: true
Kofi withdraws 100 with old pin: false
Kofi withdraws 100 with new pin: true
Owner: Kofi Boateng
Phone number: 0509876543
Balance: 1400.0
Withdrawn today: 100.0
Transactions: 2
```

### Why there is no `setBalance()` and no `getPin()`

`balance` is private, so it can only change through `deposit()`, `withdraw()` and `transfer()`. Each of those methods enforces the rules: no deposits of 0 or less, the correct PIN, enough money, and the daily limit. Each one also updates `transactionCount`, and `withdraw()` updates `withdrawnToday`. A public `setBalance()` would let any code set the balance to any value, even a negative one. It would skip all of those checks and leave the transaction count and daily-limit total wrong. Real mobile money works the same way: money only moves in through a deposit and out through a withdrawal or transfer.

There is no `getPin()` because the PIN is a secret. The wallet never needs to give it out, only to check it. `withdraw()`, `transfer()` and `changePin()` compare the PIN they are given with the stored one inside the class. A getter would let any code read the PIN and then use it to take money out. That would break the whole point of hiding it.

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

I used **Claude** (Anthropic's AI assistant, through Claude Code in the terminal) during this assignment. I used it to explain concepts and Java syntax, and when I asked, it wrote example code in the chat. I studied that code until I understood it and then wrote my own version in my files. Claude did not edit my `.java` files, except where the log below says it did. It kept this README up to date, and I made all commits myself.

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
- Started another new session and asked Claude to recover the previous one again. Claude summarised where Q1 stood, listed the next steps and wrote no code.
- Started a third new session and asked Claude to recover the previous one. Claude reviewed my finished `deposit` method, pointed out that `Main.java` should be named `WalletTest.java` to match the brief, and listed the remaining Q1 methods. It wrote no code.
- Showed Claude my first version of `deposit` (reject amounts of 0 or less). Claude confirmed the rejection check was right and explained that the `else` branch returned `true` without adding to the balance.
- Asked why `deposit` should add the amount to the balance and whether it should increase the transaction count. Claude explained that only the wallet's own methods can change `balance` because it is private, and that a successful deposit counts as a transaction while a rejected one does not.
- Asked why `deposit` is the only method that can update the balance. Claude clarified that `withdraw` will change it too. Java lets any code inside the class change a `private` field, and choosing which methods do so is a design decision.
- Showed Claude my first version of `withdraw`. Claude explained that the nested `if`s put code after `return` (an unreachable-statement error), that `pin != pin` and `amount != amount` compare a value with itself, that Strings are compared with `.equals()` against `this.pin`, that the daily-limit check must include the new amount, and that the success steps were missing.
- Showed Claude my second version of `withdraw`, with the checks no longer nested. Claude pointed out that Strings are still compared with `!=`, that `this.amount` does not exist because `amount` is a parameter and not a field, that the daily-limit check leaves out the new amount, and that the method has no `return` at the end.
- Asked what PIN the typed PIN is compared with, why `amount` is not written as `this.amount`, and why the daily-limit check adds `amount`. Claude explained that `this.pin` is the PIN stored by the constructor, that `this.` refers only to fields and `amount` is a parameter, and that the limit has to cover today's total including the new withdrawal.
- Checked my understanding of the daily-limit check with Claude. Claude confirmed it and corrected one point: `withdrawnToday` counts only this wallet's withdrawals, not other people's, because it is a non-`static` field.
- Showed Claude my first version of `transfer`. Claude explained that `deposit(MoMoWallet)` and `deposit(null)` don't compile, that the null-receiver and same-wallet checks should be `to == null` and `to == this`, that it should call `withdraw(amount, pin)` on my wallet and `to.deposit(amount)` on the receiver's (withdraw first), that the success logic was inverted, that the extra `transactionCount++` double-counts, and that `return true` was missing.
- Asked Claude to write the correct `transfer` method. Claude wrote it in the chat.
- Explained my understanding of `transfer` to Claude. Claude corrected a few points: `to == null` means there is no receiver, `to == this` means the sender and receiver are the same wallet, `withdraw` takes money from the sender's wallet, and `to.deposit(amount)` adds it to a different (receiver's) wallet. Claude confirmed how the parameters are passed through.
- Asked whether `to` refers to the other receiver's wallet object. Claude confirmed it and showed a two-wallet call example.
- Showed Claude my first version of `changePin`. Claude explained that `this.oldPin` does not exist and the comparison should be `this.pin` against `oldPin`, that the checks returned `true` instead of rejecting with `false`, that `length` needs brackets on a String, that "4 digits" also needs a digit check, and that the method never stored the new PIN or ended with `return true`.
- Asked whether all the methods I'm writing should go under the constructor. Claude explained that they are methods (not objects) and belong inside the class but outside the constructor, and pointed out that my constructor was never closed, so every method sat inside it.
- Asked Claude to write the rest of Question 1 straight into the files so I could review it and then rewrite it myself. Claude rewrote `MoMoWallet.java` (it closed the constructor properly, added full PIN validation, and wrote the finished `deposit`, `withdraw`, `transfer` and `changePin` methods and the getters, with no `setBalance()` or `getPin()`). It created `WalletTest.java`, ran it, and filled in the Q1 output and the explanation above. I will rewrite this code in my own words.
- Asked why some lines in my editor were marked red, and asked Claude to restyle `WalletTest.java` to match my coding style (no `===` headers or `|` separators). Claude explained the cause, restyled the file, and updated the Q1 output above.
