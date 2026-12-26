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
Masked phone number: 024****567
Balance: 0.0
Transactions: 0

Owner: Kofi Boateng
Phone number: 0509876543
Masked phone number: 050****543
Balance: 0.0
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
Masked phone number: 024****567
Balance: 8000.0
Transactions: 1


Withdrawals
Ama withdraws 1000 with wrong pin: false
Ama withdraws 0: false
Ama withdraws 9000, more than her balance: false
Ama withdraws 3000: true
Ama withdraws 2500, which would pass the daily limit: false
Owner: Ama Mensah
Phone number: 0241234567
Masked phone number: 024****567
Balance: 5000.0
Transactions: 2


Transfers
Ama transfers 500 to null: false
Ama transfers 500 to herself: false
Ama transfers 500 to Kofi with wrong pin: false
Ama transfers 1500 to Kofi: true
Ama transfers 600 to Kofi, which would pass the daily limit: false
Owner: Ama Mensah
Phone number: 0241234567
Masked phone number: 024****567
Balance: 3500.0
Transactions: 3

Owner: Kofi Boateng
Phone number: 0509876543
Masked phone number: 050****543
Balance: 1500.0
Transactions: 1


Changing the pin
Kofi changes pin with wrong old pin: false
Kofi changes pin to 33a3: false
Kofi changes pin to 3333: true
Kofi withdraws 100 with old pin: false
Kofi withdraws 100 with new pin: true
Owner: Kofi Boateng
Phone number: 0509876543
Masked phone number: 050****543
Balance: 1400.0
Transactions: 2

Printing the wallets with toString
Ama Mensah (024****567): GHS 3500.00
Kofi Boateng (050****543): GHS 1400.00
```

### Why there is no `setBalance()` and no `getPin()`

`balance` is private, so it can only change through `deposit()`, `withdraw()` and `transfer()`. Each of those methods enforces the rules: no deposits of 0 or less, the correct PIN, enough money, and the daily limit. Each one also updates `transactionCount`, and `withdraw()` updates `withdrawnToday`. A public `setBalance()` would let any code set the balance to any value, even a negative one. It would skip all of those checks and leave the transaction count and daily-limit total wrong. Real mobile money works the same way: money only moves in through a deposit and out through a withdrawal or transfer.

There is no `getPin()` because the PIN is a secret. The wallet never needs to give it out, only to check it. `withdraw()`, `transfer()` and `changePin()` compare the PIN they are given with the stored one inside the class. A getter would let any code read the PIN and then use it to take money out. That would break the whole point of hiding it.

---

## Question 2: Inheritance

### Output

```
Reg: GR-1234-24 | Capacity: 15
Fare for 20 km: GHS 35.00

Reg: GR-5678-23 | Capacity: 18 | Route: Madina to Accra Central
Fare for 20 km: GHS 19.00

Reg: GT-2468-22 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: AS-9012-24 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 50.00

Reg: GW-3456-23 | Capacity: 45 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 82.50
```

### Class hierarchy

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

`Trotro`, `Taxi` and `IntercityBus` each extend `Vehicle` directly. `VipBus` extends `IntercityBus`, so it is also a `Vehicle`. It inherits from both classes above it.

### Compiler error when overriding `getRegistrationNumber()` in `Taxi`

I added this method to `Taxi`:

```java
@Override
public String getRegistrationNumber () {
    return "TAXI";
}
```

Compiling gave this error:

```
Taxi.java:22: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber () {
              ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is declared `public final` in `Vehicle`. A `final` method cannot be overridden by any subclass, so the compiler rejects the code before it can run. This protects the registration number: every vehicle's real registration is reported the same way, and no subclass can replace it with a fake value. After seeing the error I removed the method again so the project compiles.

---

## Question 3: Polymorphism

### Output

```
Staff
Staff ID: E001, Name: Ama Mensah, Role: Salaried, Pay: GHS 4000.00
Staff ID: E002, Name: Kofi Boateng, Role: Hourly, Pay: GHS 3800.00
Staff ID: E003, Name: Akosua Owusu, Role: Commission, Pay: GHS 2750.00
Staff ID: E004, Name: Yaw Asante, Role: Intern, Pay: GHS 1200.00

Total payroll: GHS 11750.00

Bonus for Ama Mensah
Default bonus of 10%: GHS 400.00
Bonus of 15%: GHS 600.00

Descriptions
Ama Mensah is on a fixed amount of GHS 4000.00.
Kofi Boateng worked 180.0 hours.
Akosua Owusu sold GHS 15000.00 worth of goods.
Yaw Asante is on a fixed amount of GHS 1200.00.
```

### Compile-time and run-time polymorphism

**Compile-time polymorphism (overloading)** is in `Payroll`. It has two methods called `calculateBonus`: `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`. They have the same name but different parameter lists. When the code is compiled, Java looks at the arguments in each call and picks the matching method. `Payroll.calculateBonus(staff[0])` is tied to the 10% version and `Payroll.calculateBonus(staff[0], 15)` to the percent version before the program ever runs.

**Run-time polymorphism (overriding)** is in the subclasses. `HourlyEmployee` and `CommissionEmployee` override `calculatePay()` and `getRole()`, and `Intern` overrides `getRole()`. When `totalPayroll()`, `calculateBonus()` or `toString()` calls `calculatePay()` or `getRole()` on an `Employee` variable, Java decides which version to run while the program is running. It looks at the real object the variable points to, not at the variable's type.

**Why each employee prints the correct role:** the array is declared as `Employee[]`, but each slot holds a real `HourlyEmployee`, `CommissionEmployee`, `Intern` or plain `Employee` object. `toString()` is written once in `Employee`, and it calls `getRole()` and `calculatePay()` instead of reading the fields. When it runs on an `HourlyEmployee`, Java uses the `HourlyEmployee` versions of those methods, so it prints "Hourly" and the hourly pay. The array type only decides which methods may be called. The object decides which version runs.

---

## Question 4: Abstraction

### Output

```
Sending all notifications
Sent SMS to 0241234567: Exam timetable is now out. Cost: GHS 0.05
Sent Email to ama.mensah@st.ug.edu.gh: Your course registration for t... Cost: GHS 0.00
Sent Push to tok_8f3a91bc2d: Library closes at 10pm today. Cost: GHS 0.00
Sent SMS to 0509876543: Reminder: the DCIT 201 assignm... Cost: GHS 0.10
Failed: SMS to 12345 was not sent because the recipient is invalid.
Failed: Email to kofi.boateng.com was not sent because the recipient is invalid.

Total cost: GHS 0.15

Scheduling all notifications
SMS to 0241234567 scheduled for 2027-01-15 08:00
Email to ama.mensah@st.ug.edu.gh scheduled for 2027-01-15 08:00
SMS to 0509876543 scheduled for 2027-01-15 08:00
```

### Compiler error for `new Notification(...)`

Adding this line to `main` in `NotificationTest`:

```java
Notification n = new Notification("0241234567", "Hello");
```

gives this compiler error:

```
NotificationTest.java:6: error: Notification is abstract; cannot be instantiated
    Notification n = new Notification("0241234567", "Hello");
                     ^
1 error
```

`Notification` is declared `abstract`, so Java does not allow objects of it to be created. It has abstract methods with no body (`getChannel()`, `isValidRecipient()` and `getCost()`). A plain `Notification` object would have no code to run when `send()` called them. A notification also only makes sense as a specific channel: SMS, email or push. You can still use `Notification` as a type, as in `List<Notification>` or a `Notification` variable, as long as the object inside is one of the subclasses. After seeing the error, the line was removed so the project compiles.

### Why `Notification` is an abstract class and `Schedulable` is an interface

`Notification` is an abstract class because every notification shares real data and real code. Every notification has a recipient and a message (the `private final` fields), a constructor and getters, and the same `send()` logic. An abstract class can hold fields, constructors and finished methods, and still leave the channel-specific parts (`getChannel()`, `isValidRecipient()`, `getCost()`) abstract for each subclass. It describes what a notification *is*.

`Schedulable` is an interface because it is only an ability that some classes have. It has no fields and no shared code, just the promise of a `schedule(String dateTime)` method. SMS and email can be scheduled but push cannot, so only `SmsNotification` and `EmailNotification` implement it. A class can extend only one class but can implement many interfaces. That lets `SmsNotification` be a `Notification` and also be `Schedulable`. An interface also lets classes that are not notifications at all, such as a future meeting reminder, be scheduled too. It describes something a class *can do*.

---

## Statement on AI use

I used **Claude** (Anthropic's AI assistant, through Claude Code in the terminal) during this assignment. I used it to explain concepts and Java syntax, and when I asked, it wrote example code in the chat. I studied that code until I understood it and then wrote my own version in my files. For parts of the assignment, I asked Claude to write the code directly into my files. The log below says exactly which. I reviewed all of that code, understood it, and kept it because it matches how I would write it. It kept this README up to date, and I made all commits myself.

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
- Asked Claude to write the rest of Question 1 straight into the files so I could review it. Claude rewrote `MoMoWallet.java` (it closed the constructor properly, added full PIN validation, and wrote the finished `deposit`, `withdraw`, `transfer` and `changePin` methods and the getters, with no `setBalance()` or `getPin()`). It created `WalletTest.java`, ran it, and filled in the Q1 output and the explanation above. I reviewed the code, understood it, and kept it as written because it is how I would write it myself.
- Asked why some lines in my editor were marked red, and asked Claude to restyle `WalletTest.java` to match my coding style (no `===` headers or `|` separators). Claude explained the cause, restyled the file, and updated the Q1 output above.
- Asked whether Claude wrote getters and setters for step 8 of the question. Claude said it wrote five getters and no setters, without having seen the wording of step 8.
- Asked why I could not see the changes in `MoMoWallet.java`. Claude explained that my editor tab was showing an older, unsaved copy and how to reload the file from disk.
- Asked whether Claude wrote the `toString()` override for step 9. Claude said it had not.
- Asked Claude to write the `toString()` override (owner, masked phone number, balance to 2 decimal places). Claude wrote it in the chat.
- Asked Claude to check Question 1, fix all errors and make sure it compiles. Claude added the missing closing brace for the `MoMoWallet` class after my `toString()` method and fixed that method's indentation. It added a `toString()` test to `WalletTest.java`, compiled and ran it with no errors or warnings, and updated the Q1 output above.
- Asked Claude to check that the Question 1 code matches the brief I pasted and that the README is intact up to that point. Claude found the code matches every requirement I had pasted and the README structure is intact, and changed no code.
- Pasted the full Question 1 brief for Claude to check against. Claude found three gaps: `phoneNumber` is not `final`, `getMaskedPhone()` is missing, and there is an extra `getWithdrawnToday()` getter that the brief does not list. It changed no code.
- Asked Claude to make the code match the full brief. Claude made `phoneNumber` `final`, added `getMaskedPhone()` and made `toString()` use it, and removed the `getWithdrawnToday()` getter, which the brief does not list. In `WalletTest` it replaced the withdrawn-today line with the masked phone number, then compiled and ran it with no errors or warnings and updated the Q1 output above.

**Question 2 (Inheritance)**

- Asked what `package q2-inheritance;` at the top of my `Vehicle` class means. Claude explained what a package is, that a hyphen is not allowed in a package name, and how a package changes the way the code is compiled and run. It made no changes to my code.
- Asked whether I can remove the package line and run everything normally. Claude confirmed that I can, as long as none of the Q2 files has a package line.
- Asked Claude to write `getDetails()` (registration number and capacity). Claude wrote it in the chat.
- Asked Claude to write the `Trotro` class (adds a route, fare is `baseFare + 0.80 * km`, `getDetails()` builds on `super.getDetails()`). Claude wrote it in the chat.
- Pasted the full Question 2 brief and asked Claude to write all of it. Claude wrote `Vehicle` (completing my constructor and making the fields `private final`), `Trotro`, `Taxi`, `IntercityBus`, `VipBus` and `VehicleTest.java`. It compiled and ran the code with no errors or warnings, filled in the Q2 output and class hierarchy above, and ran the `getRegistrationNumber()` override in a temporary copy of `Taxi` to capture the real compiler error and explain it. I reviewed the code, understood it, and kept it as written because it is how I would write it myself.
- Asked whether Question 2 is done and whether it matches my coding style. Claude confirmed it is done and pointed out where the style differs from mine: no space before brackets in method declarations, indented methods, the `? :` operator, and fewer comments. It changed no code.
- Asked Claude to rewrite the Question 2 code in my coding style so I can understand it when I review it. Claude added a space before the brackets in method declarations, put methods at the left edge like my `Vehicle`, replaced `? :` with `if`/`else`, used an index `for` loop in `VehicleTest`, and added lowercase comments explaining each step. The output is unchanged. It also updated the compiler error in the README, whose line number changed.

**Question 3 (Polymorphism)**

- Pasted the full Question 3 brief and asked Claude to write all of it in my coding style. Claude wrote `Employee`, `HourlyEmployee`, `CommissionEmployee`, `Intern`, `Payroll` and `PayrollTest.java`. It compiled and ran them with no errors or warnings, and filled in the Q3 output and the explanation of compile-time and run-time polymorphism above. I reviewed the code, understood it, and kept it as written because it is how I would write it myself.

**Question 4 (Abstraction)**

- Pasted the full Question 4 brief and asked Claude to write all of it in my coding style. Claude wrote `Notification`, `Schedulable`, `SmsNotification`, `EmailNotification`, `PushNotification`, `NotificationService` and `NotificationTest.java`. It compiled and ran them with no errors or warnings, and filled in the Q4 output above. It also tried `new Notification(...)` in a temporary copy of `NotificationTest` to capture the real compiler error, and wrote the explanations above. I reviewed the code, understood it, and kept it as written because it is how I would write it myself.

**General**

- Told Claude I had reviewed the code it wrote for all four questions and would write it the same way myself. I asked it to update this log to say so, instead of saying I would rewrite it. Claude updated the log and the statement above.
