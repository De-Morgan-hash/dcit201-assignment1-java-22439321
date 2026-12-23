# DCIT 201 - ASSIGNMENT 1

* **NAME: NAADAAR SAMUEL MAAMENIENO**
* **ID: 22439321**
* **[Public Github Repository](https://github.com/De-Morgan-hash/dcit201-assignment1-java-22439321.git)**

---

## QUESTION 1

### ENCAPSULATION

#### HOW TO RUN 
```console
javac MomoWallet.java WalletTest.java

java WalletTest
```

#### OUTPUT
```console
--- DEPOSITS ---
Valid Deposit (GHS 6000) 
Invalid amount to be deposited.
Invalid Deposit (GHS -50) 

--- WITHDRAWALS ---
Invalid pin number
Wrong PIN withdrawal
Successful withdrawal (GHS 500)
Amount exceeds daily limit
Exceeds daily limit (GHS 4800)
Invalid amount to withdraw
Larger than balance (GHS 10000)

--- TRANSFER ---
Transfer GHS 1200 from Kwame to Joyce

--- CHANGE PIN ---
Changing Kwame's pin to 4583
Withdraw GHS 200 with new pin

--- INVALID PHONE NUMBER ---
Caught expected error: null

--- FINAL WALLET STATES ---
Kwame Mensah (024****456): GHS 5300.00 | Transactions: 3
Joyce Blessing (055****543): GHS 0.00 | Transactions: 0
```

* **Why there is no `setBalance()` method:**
A wallet's balance has controlled access and validation, and is only subject to change by actions like `deposit()`, `withdraw()`, or `transfer()`.

* **Why there is no `getPin()` method:**
A Pin is sensitive security information. Exposing it through a getter violates data hiding principles _(encapsulation)_ by allowing external classes to read or print the user's secret Pin. Instead, the class only allows internal verification or updating it securely via `changePin()`.

* **What could go wrong if `balance` were `public`:** 
if `balance` were public, any external code could directly modify it (e.g., `wallet.balance = 1000000` or `wallet.balance = -500`), which bypasses all business rules such as checking for sufficient funds, enforcing the `DAILY_LIMIT`, requiring a valid Pin, and updating `transactionCount`, leading to curropted data and major security vulnerabilities.


### INHERITANCE 

#### HOW TO RUN  
```console
javac Vehicle.java Trotro.java Taxi.java IntercityBus.java VipBus.java VehicleTest.java

java VehicleTest
```

#### OUTPUT
```console
Registration num: GR-1234-44 | Capacity: 15 | Route : Madina - Circle | 10km Fare: GHS 13.00
Registration num: GW-5678-25 | Capacity: 4 | A/C: true | 10km Fare: GHS 30.00
Registration num: GT-9012-24 | Capacity: 45 | STC | 10km Fare: GHS 65.00
Registration num: GE-3456-26 | Capacity: 35 | VIP Jeoun | Wi-Fi: true | 10km Fare: GHS 142.50
```

#### CLASS HIERARCHY DIAGRAM 
```mermaid
classDiagram
    class Vehicle {
        +String registrationNumber
        +int capacity
        +double baseFare
        final double RATE_PER_KM

        +String getRegistrationNumber()
        +int getCapacity()
        +double calculateFare(km)
        +String getDetails()
    }


    class Trotro {
        +String route

        @Override
        +double calculateFare(km)
        
        @Override
        +String getDetails()
    }

    class Taxi {
        +boolean airconditioned

        @Override
        +double calculateFare(km)
        
        @Override
        +String getDetails()
    }

    class IntercityBus {
        +String company

        +String getCompany()

        @Override
        String getDetails()
    }

    class VipBus {
        +boolean hasWifi

        @Override
        +double calculateFare(km)
        
        @Override
        +String getDetails()
    }

    Vehicle <|-- Trotro
    Vehicle <|-- Taxi
    Vehicle <|-- IntercityBus
    IntercityBus <|-- VipBus
```

#### ERROR MESSAGE FOR OVERRIDDEN METHOD
```console
Taxi.java:29: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public final String getRegistrationNumber() {
                        ^
  overridden method is final
Taxi.java:30: error: registrationNumber has private access in Vehicle
        return this.registrationNumber;
                   ^
2 errors
```

#### EXPLANATION 

* The compiler throws these errors because `Taxi` tries to override a final method `getRegistrationNumber()` that `Vehicle` has locked against modification, and tries to directly access a private variable `registrationNumber` that is hidden inside Vehicle


### POLYMORPHISM

#### HOW TO RUN 
```console
javac Employee.java CommissionEmployee.java HourlyEmployee.java Intern.java Payroll.java PayrollTest.java

java PayrollTest
```

#### OUTPUT
```console
--- STAFF DIRECTORY ---
EMP-001 | Kwame Mensah | Salaried | 4500.00
INT-002 | Ama Osei | Intern | 1200.00
HRL-003 | Kofi Boateng | Hourly | 4562.50
COM-004 | Abena Owusu | Commission | 3200.00

--- PAYROLL SUMMARY ---
Total Payroll: GHS 13462.50

--- BONUS BREAKDOWN (Abena Owusu) ---
Default Bonus (10%): GHS 320.00
Custom Bonus (15%): GHS 480.00

--- EMPLOYEE DESCRIPTION ---
Kwame Mensah is on a fixed amount.
Ama Osei is on a fixed amount.
Kofi Boateng worked 175.00 hours.
Abena Owusu made 15000.00 in sales
```

* **Compile-Time Polymorphism (Method Overloading):**
  This is shown in the `Payroll` class with the two overloaded `calculatedBonus` methods:
  * `calculateBonus(Employee e) (takes 1 parameter and applies a default 10% rate)`
  * `calculateBonus(Employee e, double percent)` (takes 2 parameters to a custom percentage)


  When `PayrollTest` calls `Payroll.calculateBonus(target)` and `Payroll.calculateBonus(target, 15.0)`, the java compiler determines which version of the method to execute at compile time based on the number and types of arguments passed.


* **Run-Time Polymorphism (Method Overriding):**
  This is shown through the overidden `calculatePay()` and `getRole()` methods across the `Employee` subclasses (`Intern`, `HourlyEmployee`, and `CommissionEmployee`), as well as `toString()` in `Employee`.
  * In `Payroll.totalPayroll(Employee[] staff)`, calling `e.calculatePay()` invokes the specific subclass implementation (`HourlyEmployee`'s overtime formula, `CommissionEmployee`'s base + commission or `Employee`'s base salary) depending on the actual object type at runtime.
  *Similarly, printing each `Employee` object in `PayrollTest` triggers `Employee.toString()`, which class `this.getRole()` and `this.calculatePay()`.

* **why each employee prints the correct role even though the array type is `Employee[]`:**
  In Java, a parent-class reference variable (like `Employee e`) can hold a reference to any child-class object (`Intern`, `HourlyEmployee`, or `CommissionEmployee`), which is known as **upcasting**. While the **reference type** (`Employee`) tells the compiler which method are legal to call, Java uses **dynamic method dispatch** at runtime to look up the actual object's class in memory (`e.g., HourlyEmployee`) and execute its overridden `getRole()` method rather than the parent `Employee` version.


### ABSTRACTION 

#### HOW TO RUN 
```console
javac Notification.java EmailNotification.java PushNotification.java SmsNotification.java Schedulable.java NotificationService.java NotificationTest.java

java NotifcationTest
```

#### OUTPUT
```console
--- SENDING NOTIFICATIONS ---                          
SMS                                                    
 0244123455  
 [Your class starts at 10 AM.] 
 0.05
SMS 
 0501234567 
 [This is a long SMS message des...] 
 0.10
Email 
 student@ug.edu.gh 
 [Your assignment submission was...] 
 0.00
Push 
 tok_abcdef123456 
 [New lecture notes uploaded.] 
 0.00
Invalid Recipient
Total Cost: GHS 0.15

 --- SCHEDULING NOTIFICATIONS ---
SMS scheduled for 0244123455 at 2026-12-25 09:00
SMS scheduled for 0501234567 at 2026-12-25 09:00
Email scheduled for student@ug.edu.gh at 2026-12-25 09:00
```

#### ERROR MESSAGE OF ATTEMPTED CREATION OF OBJECT FOR ABSTRACT CLASS 

* **Trying `new Notification(...)` in `main` (Compiler Error):**
  When attempting to instantiate `Notification` directly in `NotificationTest.main` (e.g., `new Notification("0244123455", "Test");`), the Java compiler produces the following error:

  ```console
  NotificationTest.java:29: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("02232432", "Test");
                         ^
  1 error
  ```

* **Compiler Error Explanation:**
  `Notification` is declared with the `abstract` keyword and contains unimplemented abstract methods (`getChannel()`, `isValidRecipient()`, and `getCost()`). Because an incomplete blueprint rather than a concrete type, Java prevents creating objects directly from it using `new`. Only subclasses that implement all abstract methods (such as `SmsNotification`, `EmailNotification`, and `PushNotification`) can be instantiated.

**Note:** AI assistance was used to help troubleshoot syntax/logic errors, verify OOP concepts, and structure this `README.md`.
