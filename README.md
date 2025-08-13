# 🏦 **ATM Machine Simulation (Java)**

**Java console-based ATM application** that allows users to:
- 🔑 Authenticate using ATM Number & PIN
- 💰 Check account balance
- 💵 Withdraw and deposit cash
- 🧾 View recent transaction history (Mini Statement)

This project demonstrates **Core Java & OOP concepts** in a simple, interactive way.

## 📖 **Project Description**

The **ATM Machine Simulation** is a console program built in Java to mimic the essential operations of a real ATM.  
It authenticates users, offers a menu-driven interface, and updates the balance dynamically based on user transactions.  
The **Mini Statement** feature stores and displays recent deposits and withdrawals.

## 📂 **Project Structure**

ATMmachineproject/

├── ATM.java # Data class for account balance & amounts
├── ATMOperationInf.java # Interface defining ATM operations
├── ATMOperationImpl.java # Business logic implementation
├── ATMTest.java # Main program for user interaction

## ✨ **Key Features**

- 🔐 **Login Authentication** – Secure access with ATM number & PIN.
- 💵 **Cash Withdrawal** – Withdraw in multiples of ₹500 with balance check.
- 💰 **Cash Deposit** – Add money to the account and update history.
- 📊 **Balance Inquiry** – View current account balance instantly.
- 🧾 **Mini Statement** – View last transactions (deposit/withdraw).
- ⚠️ **Error Handling** – Handles invalid inputs & insufficient balance.

## 🛠️ **Technologies Used**

- ☕ **Java SE** (Core Java)
- 📚 **Java Collections API** (`Map`, `HashMap`)
- ⌨️ **Scanner** for user input

## 💡 **Concepts Applied**

- **Encapsulation** – Private fields with getters/setters in `ATM`.
- **Abstraction** – `ATMOperationInf` interface for ATM operations.
- **Polymorphism** – Interface reference with implementation object.
- **Collections Framework** – `HashMap` to store mini statements.
- **Control Flow** – Loops & conditionals for menu navigation.

