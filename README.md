# DCIT 201 - ASSIGNMENT 1

* **NAME: NAADAAR SAMUEL MAAMENIENO**
* **ID: 22439321**
* **[Public Github Repository](https://github.com/De-Morgan-hash/dcit201-assignment1-java-22439321.git)**

---

### QUESTION 1

### How to Run 
```console
javac MomoWallet.java WalletTest.java

java WalletTest
```

### OUTPUT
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



### QUESTION 2

### How to Run 
```console
javac Vehicle.java Trotro.java Taxi.java IntercityBus.java VipBus.java VehicleTest.java

java VehicleTest
```

### OUTPUT
```console
Registration num: GR-1234-44 | Capacity: 15 | Route : Madina - Circle | 10km Fare: GHS 13.00
Registration num: GW-5678-25 | Capacity: 4 | A/C: true | 10km Fare: GHS 30.00
Registration num: GT-9012-24 | Capacity: 45 | STC | 10km Fare: GHS 65.00
Registration num: GE-3456-26 | Capacity: 35 | VIP Jeoun | Wi-Fi: true | 10km Fare: GHS 142.50
```

### CLASS HIERARCHY DIAGRAM 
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

### ERROR MESSAGE FOR OVERRIDDEN METHOD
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

### EXPLANATION 

* The compiler throws these errors because `Taxi` tries to override a final method `getRegistrationNumber()` that `Vehicle` has locked against modification, and tries to directly access a private variable `registrationNumber` that is hidden inside Vehicle