# DCIT 201 Assignment 1

Name: Prince Adonu  
Student ID: 22481545  
Repository: https://github.com/cixmant123/dcit201-assignment1-java-22481545

## Question 1: Encapsulation

Run:

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:

```text
Deposited: $6000.0
Valid deposits: true
Invalid deposit: false
Wrong Pin withdrawal: false
Successful withdrawal: true
Deposited: $500.0
Transfer: true
More than balance: false
Over daily limit: false
Transfer to null : false
Transfer to self: false
Change Pin: true
Change Pin with wrong old pin: false
Caught exception for invalid phone number: Invalid phone number format. It should start with '0' followed by 9 digits.
Caught exception for invalid pin: Pin should be an exactly 4-digit number.
Ama Mensah (024****567): GHS 4500.00| Transactions: 3
Kofi Boateng (020****321): GHS 500.00| Transactions: 1
```

There is no `setBalance()` because the balance may only change through methods that check the rules. There is no `getPin()` because the PIN is secret. If `balance` were public, any code could change it, even to a negative amount, without a PIN.

## Question 2: Inheritance

Run:

```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

Output:

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina-Legon
Fare for 20 km: GHS 19.00
Reg: GT-5678-24 | Capacity: 4 | Air Conditioned: Yes
Fare for 20 km: GHS 48.00
Reg: AS-9012-24 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GW-3456-24 | Capacity: 30 | Company: VIP | Wi-Fi: Yes
Fare for 20 km: GHS 90.00
```

Class hierarchy:

```text
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

Compiler error:

```text
Taxi.java:22: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is `final` in `Vehicle`, so `Taxi` is not allowed to override it.

## Question 3: Polymorphism

Run:

```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:

```text
E001 | John Doe | Salaried | GHS 3000.00
H001 | Jane Smith | Hourly | GHS 3500.00
C001 | Alice Johnson | Commission | GHS 4500.00
I001 | Bob Brown | Intern | GHS 1200.00
Total Payroll: GHS 12200.00
Bonus (10%): GHS 300.00
Bonus (15%): GHS 450.00
John Doe is an employee with a fixed salary.
Jane Smith worked 170.0 hours.
Alice Johnson sold GHS 50000.00
Bob Brown is an employee with a fixed salary.
```

Compile-time polymorphism: the two `calculateBonus` methods are overloaded, and Java picks one from the arguments. Run-time polymorphism: `calculatePay()` and `getRole()` are overridden, and Java picks the version from the actual object, so each employee prints the correct role even in an `Employee[]` array.

## Question 4: Abstraction

Run:

```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

Output:

```text
SMS to 0241234567: Lectures resume on Monday. | Cost: GHS 0.05
Email to ama@st.ug.edu.gh: Your results are ready. Please... | Cost: GHS 0.00
Push to tok_abc12345: Library closes at 8pm. | Cost: GHS 0.00
Failed: invalid  SMS recipient: 12345
SMS to 0207654321: Reminder, Reminder, Reminder, ... | Cost: GHS 0.10
Total cost : GHS 0.15
SMS to 0241234567 scheduled for 2027-01-05 09:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-05 09:00
SMS to 0207654321 scheduled for 2027-01-05 09:00
```

Compiler error:

```text
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
        new Notification("a", "b");
        ^
1 error
```

`Notification` is abstract, so no object can be created from it directly. It is an abstract class because all notifications share fields and code such as `send()`. `Schedulable` is an interface because it is only an ability that some channels have.
