# DCIT 201 Assignment 1 - Java

- **Name:** Afrane Osborn
- **Student ID:** 22483938
- **Repository:** https://github.com/osbornafrane04-png/dcit201-assignment1-java-22483938

## How to Run

Each question folder compiles and runs independently with no package statements:

```bash
cd q1-encapsulation && javac *.java && java WalletTest
cd ../q2-inheritance && javac *.java && java VehicleTest
cd ../q3-polymorphism && javac *.java && java PayrollTest
cd ../q4-abstraction && javac *.java && java NotificationTest
```

## Outputs

### Q1: WalletTest
```text
Valid deposit: true
Invalid deposit (-50): false
Withdraw wrong PIN: false
Valid withdraw (500): true
Transfer w1 -> w2 (1000): true
Withdraw > balance: false
Withdraw > daily limit: false
Change PIN: true
Invalid phone caught: Phone number must be 10 digits starting with 0.
Afrane Osborn (024****567): GHS 4500.00 | Txns: 3
Ama Mensah (020****567): GHS 1000.00 | Txns: 1
```

### Q2: VehicleTest
```text
Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina | 20km Fare: GHS 19.00
Reg: GW-4411-23 | Capacity: 4 | A/C: Yes | 20km Fare: GHS 48.00
Reg: GT-8820-25 | Capacity: 45 | Company: STC | 20km Fare: GHS 55.00
Reg: GE-9001-26 | Capacity: 38 | Company: VIP Jeoun | Wi-Fi: Yes | 20km Fare: GHS 105.00
```

### Q3: PayrollTest
```text
[S001] Kwame Boateng (Salaried): GHS 4500.00
  -> Kwame Boateng is on a fixed amount.
[H002] Efua Mensah (Hourly): GHS 4375.00
  -> Efua Mensah worked 170.0 hours.
[C003] Kojo Antwi (Commission): GHS 3200.00
  -> Kojo Antwi sold GHS 15000.00.
[I004] Afrane Osborn (Intern): GHS 1200.00
  -> Afrane Osborn is on a fixed amount.
Total Payroll: GHS 13275.00
Bonus (10%) for Kwame Boateng: GHS 450.00
Bonus (15%) for Kwame Boateng: GHS 675.00
```

### Q4: NotificationTest
```text
[SMS] To: 0241234567 | Msg: Exams start next Monday. | Cost: GHS 0.05
[SMS] To: 0241234567 | Msg: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... | Cost: GHS 0.10
[EMAIL] To: aosborn@st.ug.edu.gh | Msg: Lab 3 slides are ready. | Cost: GHS 0.00
[PUSH] To: tok_device_998877 | Msg: New DCIT 201 announcement. | Cost: GHS 0.00
FAILED [EMAIL] Invalid recipient: invalid-email
Total Cost: GHS 0.15
SMS scheduled for 2026-12-28 08:00 to 0241234567
SMS scheduled for 2026-12-28 08:00 to 0241234567
Email scheduled for 2026-12-28 08:00 to aosborn@st.ug.edu.gh
```

## Answers to "In your README" Questions

### Question 1: Encapsulation
- **Why there is no `setBalance()`:** External code must not overwrite the balance directly because that would bypass deposit, withdrawal, transfer, daily limit, and transaction count rules.
- **Why there is no `getPin()`:** Exposing the PIN outside `MoMoWallet` would leak sensitive security credentials.
- **What could go wrong if `balance` were `public`:** Any external class could set a negative balance, withdraw money without a valid PIN, exceed the `DAILY_LIMIT` of GHS 5,000.00, or change the balance without incrementing `transactionCount`.

### Question 2: Inheritance
Class hierarchy diagram:
```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

Compiler error when attempting to override `getRegistrationNumber()` in `Taxi`:
```text
Taxi.java: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
```
- **Explanation:** `getRegistrationNumber()` is marked `final` in `Vehicle`, which prevents subclasses from overriding or altering its implementation so a vehicle's registration number behavior remains locked.

### Question 3: Polymorphism
- **Compile-time polymorphism (method overloading):** In `Payroll`, `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)` share the same method name with different parameter lists. The compiler decides which one to call based on the arguments passed.
- **Run-time polymorphism (method overriding / dynamic dispatch):** In `PayrollTest`, the array type is `Employee[]`, but each slot holds a different subclass (`Employee`, `HourlyEmployee`, `CommissionEmployee`, `Intern`). When `toString()` calls `getRole()` and `calculatePay()`, Java checks the actual object type at runtime and runs that subclass's overridden method.

### Question 4: Abstraction
Compiler error when attempting `new Notification(...)` in `main`:
```text
NotificationTest.java: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
```
- **Explanation:** An abstract class is incomplete because it declares abstract methods (`getChannel()`, `isValidRecipient()`, `getCost()`) with no body, so Java does not allow creating objects directly from it.
- **Why `Notification` is an abstract class while `Schedulable` is an interface:** `Notification` represents a shared "is-a" base concept that holds common state (`recipient`, `message`), a constructor, getters, and a shared `final send()` method. `Schedulable` represents an optional capability ("can be scheduled") that only SMS and Email support, while Push does not.

## AI Usage Statement
AI tools were used to explain OOP concepts, review assignment requirements, and assist with structuring starter Java code and documentation. All code was reviewed and checked locally for compilation and correctness before submission.