DCIT 201 Assignment 1 – Object-Oriented Programming in Java

Student Information

- Full Name: Nantogmah Mufida Maltiti
- Student ID: [22469559]
- Course: DCIT 201 – Programming I
- Academic Year: 2026/2027
- Programming Language: Java

GitHub Repository

Repository Link: [https://github.com/Titi-1-mufi/dcit201-assignment1-java--22469559-.git

Question 1: Encapsulation – Mobile Money Wallet

Description

This question implements a simple Mobile Money Wallet system using encapsulation.

The "MoMoWallet" class protects important information such as the owner's PIN and wallet balance by making the fields private.

Classes

- "MoMoWallet.java"
- "WalletTest.java"

Program Output
"C:\Program Files\Eclipse Adoptium\jdk-21.0.13.9-hotspot\bin\java.exe" "-javaagent:C:\Program Files\JetBrains\IntelliJ IDEA 2026.2.4\lib\idea_rt.jar=57729" -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath C:\Users\HomePC\Desktop\amitproj\DCIT201_Assignment1\out\production\DCIT201_Assignment1 WalletTest
Valid Deposit:true
Invalid Deposit:false
Wrong MOMO Pin:false
Successful Withdrawal:false
Successful Transfer:true
Insufficient balance:false
Daily Limit Exceeded:false
Pin Change:true
wrong phone caught:phone number must begin with 0 and contain 10digits

Final wallet details
Imoro Fataw(023****567):GHS1900.000000
Ama Asantewaa(054****982):GHS100.000000

Process finished with exit code 0

Explanation

1. Why does the class have no setBalance()?

The class does not have a "setBalance()" method because the balance should not be changed directly from outside the class. All changes must go through methods such as "deposit()", "withdraw()" and "transfer()". These methods check the rules before changing the balance.

2. Why does the class have no getPin()?

The PIN is private and should remain confidential. Providing a getter would allow external code to retrieve the PIN, which could compromise the security of the wallet.

3. What could go wrong if balance were public?

If the balance were public, other parts of the program could change it directly without following the wallet's rules. Someone could set an incorrect balance, add money without depositing or bypass withdrawal restrictions. Making it private protects the integrity of the wallet.

Question 2: Inheritance – Transport Fares

Description

This question implements a transport fare system using inheritance.

The "Vehicle" class contains common vehicle information and methods. Other vehicle classes inherit from it and provide their own behaviour where required.

Classes

- "Vehicle.java"
- "Trotro.java"
- "Taxi.java"
- "IntercityBus.java"
- "VipBus.java"
- "VehicleTest.java"

Class Hierarchy

                 Vehicle
                    |
       ---------------------------
       |            |            |
     Trotro        Taxi     IntercityBus
                                  |
                                VipBus

Program Output
"C:\Program Files\Eclipse Adoptium\jdk-21.0.13.9-hotspot\bin\java.exe" "-javaagent:C:\Program Files\JetBrains\IntelliJ IDEA 2026.2.4\lib\idea_rt.jar=53710" -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath C:\Users\HomePC\Desktop\amitproj\DCIT201_Assignment1\out\production\DCIT201_Assignment1 VehicleTest
Reg:v288|Capacity:3
20Km Fare:GHS60.0
Reg:T6536|Capacity:23|Route:Accra-Tema
20Km Fare:GHS19.5
Reg:Tx526|Capacity:4
20Km Fare:GHS54.0
Reg:Ib253|Capacity:74|Company:STC
20Km Fare:GHS275.0
Reg:Vb2535|Capacity:45|Company:VIP|Wifi:false
20Km Fare:GHS198.0

Process finished with exit code 0

Explanation

Why can getRegistrationNumber() not be overridden in Taxi?

The "getRegistrationNumber()" method in the "Vehicle" class is declared "final".

A final method cannot be overridden by a subclass. This prevents subclasses from changing the implementation of that method.

Compiler error
'getRegistrationNumber()' cannot override 'getRegistrationNumber()' in 'Vehicle'; overridden method is final

Question 3: Polymorphism – Staff Payroll

Description

This question implements a staff payroll system using polymorphism.

The system calculates the salaries of different categories of employees using a common parent class called "Employee".

Classes

- "Employee.java"
- "HourlyEmployee.java"
- "CommissionEmployee.java"
- "Intern.java"
- "Payroll.java"
- "PayrollTest.java"

Program Output
"C:\Program Files\Eclipse Adoptium\jdk-21.0.13.9-hotspot\bin\java.exe" "-javaagent:C:\Program Files\JetBrains\IntelliJ IDEA 2026.2.4\lib\idea_rt.jar=53069" -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath C:\Users\HomePC\Desktop\amitproj\DCIT201_Assignment1\out\production\DCIT201_Assignment1 PayrollTest
STAFF DETAILS
Staff ID: ST001
Name: Ama
Role: Salaried
Monthly Pay: GHS 5000.0
Staff ID: ST002
Name: Kojo
Role: Hourly
Monthly Pay: GHS 4750.0
Staff ID: ST003
Name: Abena
Role: Commission
Monthly Pay: GHS 2500.0
Staff ID: ST004
Name: Kofi
Role: Intern
Monthly Pay: GHS 1200.0

TOTAL PAYROLL
Total Payroll: GHS 13450.0

BONUS CALCULATION
10% Bonus: GHS 500.0
15% Bonus: GHS 750.0

EMPLOYEE DESCRIPTIONS
Ama is on a fixed monthly salary of GHS 5000.0.
Kojo worked 180.0 hours.
Abena sold GHS 10000.0.
Kofi is on a fixed stipend of GHS 1200.

Process finished with exit code 0


Explanation

1. Which parts of the code demonstrate compile-time polymorphism?

The overloaded "calculateBonus()" methods in the "Payroll" class demonstrate compile-time polymorphism.

One method accepts an employee object and calculates a 10% bonus, while the other accepts an employee object and a percentage to calculate a bonus using the supplied percentage.

The compiler determines which method to call based on the arguments supplied.

2. Which parts demonstrate runtime polymorphism?

Runtime polymorphism is demonstrated through method overriding in the employee subclasses.

The subclasses provide their own implementations of methods such as "calculatePay()" and "getRole()".

3. Why does each employee print the correct role even though the array type is Employee[]?

The array stores different employee subclass objects using the common parent type "Employee".

When an overridden method such as "getRole()" is called, Java determines the actual object type at runtime and executes the appropriate subclass implementation.

This allows each employee to display the correct role even though all the objects are stored in one "Employee[]" array.

Question 4: Abstraction – Student Notification Service

Description

This question implements a notification service using abstraction.

The system supports SMS, email and push notifications. The abstract "Notification" class provides a common structure for all notification types, while each subclass implements its own behaviour.

Classes and Interface

- "Notification.java"
- "Schedulable.java"
- "SmsNotification.java"
- "EmailNotification.java"
- "PushNotification.java"
- "NotificationService.java"
- "NotificationTest.java"

Program Output
"C:\Program Files\Eclipse Adoptium\jdk-21.0.13.9-hotspot\bin\java.exe" "-javaagent:C:\Program Files\JetBrains\IntelliJ IDEA 2026.2.4\lib\idea_rt.jar=58686" -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath C:\Users\HomePC\Desktop\amitproj\DCIT201_Assignment1\out\production\DCIT201_Assignment1 NotificationTest
SENDING NOTIFICATIONS
Channel: SMS
Recipient: 0241234567
Message: Your lecture starts at 9 AM.
Cost: GHS 0.05
Channel: SMS
Recipient: 0201234567
Message: This is a very important unive...
Cost: GHS 0.10
Channel: Email
Recipient: student@gmail.com
Message: Your examination timetable is ...
Cost: GHS 0.00
Channel: Push Notification
Recipient: tok_123456789
Message: You have received a new notifi...
Cost: GHS 0.00
Failed: Invalid recipient for SMS notification.

TOTAL NOTIFICATION COST
Total Cost: GHS 0.15

SCHEDULED NOTIFICATIONS
SMS scheduled for 2026-12-23 09:00 to 0241234567
SMS scheduled for 2026-12-23 09:00 to 0201234567
Email scheduled for 2026-12-23 09:00 to student@gmail.com

Process finished with exit code 0


Explanation

1. What happens when you try to instantiate Notification directly?

The "Notification" class is abstract. Abstract classes cannot be instantiated directly.

Only concrete subclasses that implement the required abstract methods can be instantiated.

Compiler error
'Notification' is abstract; cannot be instantiated

2. Why is Notification an abstract class?

"Notification" is an abstract class because it provides common properties and behaviour that all notification types share.

It contains fields such as the recipient and message, as well as common methods such as "send()".

It also declares abstract methods that the subclasses must implement differently.

3. Why is Schedulable an interface?

"Schedulable" is an interface because it defines a behaviour that different notification classes can implement.

SMS and email notifications implement the interface because they can be scheduled. Push notifications do not implement it because the assignment does not require them to be schedulable.

How to Compile and Run the Programs

Each question is stored in its own folder and can be compiled and run separately.

Question 1

cd q1-encapsulation
javac *.java
java WalletTest

Question 2

cd q2-inheritance
javac *.java
java VehicleTest

Question 3

cd q3-polymorphism
javac *.java
java PayrollTest

Question 4

cd q4-abstraction
javac *.java
java NotificationTest


AI Tool Usage

AI tools were used to help explain Java programming concepts, understand compiler and runtime errors, and support debugging.

The implementation and testing of the assignment were carried out by myself.

Conclusion

This assignment provided an opportunity for me to understand and apply the four main principles of object-oriented programming in Java: encapsulation, inheritance, polymorphism and abstraction.

It also helped me  develop practical skills in creating classes, using constructors, applying inheritance, overriding and overloading methods, and testing Java programs.