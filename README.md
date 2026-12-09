MiniBank: My Backend Project

A small banking application created as part of my journey into backend development. 
This project is my practical learning space where I explore Java, programming fundamentals, and backend development step by step.

Project started: 29 November 2026

Project completed: ???

----------
Day 1: 29 November 2026

My first introduction to Java and programming fundamentals.

  1. Installed and configured Java on my computer.
  
  2.Learned the basic syntax of Java.
  
  3.Studied loops, conditional statements, nested conditions, while loops, and for loops.
    
  4.Applied my knowledge in practice by building the first version of a console-based banking application.
  
  5.Implemented basic banking operations:
    
    Deposit money into an account.
    
    Withdraw money from an account.
    
    Check the account balance.

----------
Day 2: 30 November 2026

Introduction to Object-Oriented Programming (OOP)

  1.Learned the fundamentals of object-oriented programming:
    
    What classes and objects are.
      
    How to create classes and objects.
      
    The difference between classes and objects.
    
    How to access and modify object fields.
    
  2. Added an Account class and created two objects based on it in my banking application.
    
  3. Uploaded my project to GitHub and updated the README file.

----------
Day 3: 1 December 2026

Methods and access modifiers in Java.

  1. Learned how to add methods to a class, how parameters and return types work (void, boolean), and the difference between public and private.

  2. Refactored the banking application:

    Moved the account logic from Main into the Account class.

    Added showBalance(), deposit(int amount) and withdraw(int amount).

    Made balance private, so it changes only through methods (encapsulation).

    withdraw() returns a boolean, so Main decides what to show the user.

    Rewrote the menu to work with a single Account object.

  3. Worked with Git: created a separate branch for week 2 and pushed it to GitHub.

----------
Day 4: 2 December 2026

Constructors and the this keyword.

  1. Learned how constructors work and what the this keyword is used for:

    this.field to distinguish a field from a parameter with the same name.

    this(...) to call another constructor of the same class (constructor chaining).

    Constructor overloading: two constructors with the same name and different parameters.

  2. Improved the banking application:

    Added a constructor that sets the owner and the starting balance.

    Added a default constructor that calls the main one through this(...).

    A negative starting balance is replaced with 0.

    deposit() and withdraw() reject zero and negative amounts and return a boolean, so Main decides what to show the user.

----------
Day 5: 3 December 2026

Getters, setters and encapsulation.

  1. Learned what getters and setters are and why they are used:

    A getter reads a private field from outside the class.

    A setter changes a private field through a validation check.

    Why balance has a getter but no setter: it changes only through deposit() and withdraw(), where the rules are enforced.

    String checks: isEmpty() vs isBlank().

  2. Improved the banking application:

    Made the owner field private.

    Added getOwner() and getBalance().

    Added setOwner(), which rejects empty and whitespace-only names and returns a boolean.

    The welcome message now shows the owner name via getOwner().

----------
Day 6: 4 December 2026

The static keyword.

  1. Learned what static means and how it is used:

    A static field belongs to the class and is shared by all objects; an instance field belongs to each object separately.

    A static method is called on the class, without creating an object, and cannot access instance fields.

    Why main() and printMenu() are static.

  2. Improved the banking application:

    Added a static counter lastAccountNumber, shared by all Account objects.

    Every new account gets its own accountNumber, assigned in the constructor.

    Added getAccountNumber(); the welcome message now shows the account number.

----------
Day 7: 5 December 2026

toString(), equals() and @Override.

  1. Learned how Object methods are overridden in a class:

    @Override marks a method that replaces one inherited from Object; the compiler reports a mistake in the signature.

    toString() returns a readable description of an object; println(object) calls it automatically.

    == compares references (is it the same object in memory), while equals() compares by the rule written in the method.

    equals() takes an Object parameter, so the type is checked with instanceof first.

    Pattern matching with instanceof (obj instanceof Account other).

  2. Improved the banking application:

    Added toString() to Account: "Account #1, owner: Maksim, balance: 1000".

    Added equals() that compares accounts by accountNumber, because it is unique and never changes (owner and balance can both change).

----------
Day 8: 7 December 2026

Enums, LocalDateTime and the Transaction class.

  1. Learned how enums work and when to use them instead of strings, and how to get the current date and time with LocalDateTime.

  2. Improved the banking application:

    Added the Transaction class with amount, type and creation time; it has no setters because a completed operation does not change.

    Added the OperationType enum (DEPOSIT, WITHDRAWAL).

    Every successful deposit() and withdraw() now creates a Transaction.

----------
Day 9: 9 December 2026

Inheritance.

  1. Learned how inheritance works: extends, super(...), protected, and the order of constructor calls (parent first, then child).

  2. Improved the banking application:

    Added CheckingAccount, which extends Account.

    Added SavingsAccount with an interest rate and addInterest(), which uses the inherited deposit().