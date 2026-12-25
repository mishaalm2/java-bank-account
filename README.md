# java-bank-account

The same idea written several times. Each folder adds something new, so you can see the progress.

## 1-setters

First version with setters, deposit and withdraw.

| File | What it does |
|---|---|
| [`AccountDemo.java`](1-setters/AccountDemo.java) | Creates an account, deposits and withdraws |

## 2-constructor

Account created with a constructor.

| File | What it does |
|---|---|
| [`BankAccount.java`](2-constructor/BankAccount.java) | Account with a constructor, deposit and withdraw |
| [`AccountDemo.java`](2-constructor/AccountDemo.java) | Runs the account |

## 3-encapsulation

Private fields with getters and setters.

| File | What it does |
|---|---|
| [`BankAccount.java`](3-encapsulation/BankAccount.java) | Fully encapsulated account |
| [`BankAccountTest.java`](3-encapsulation/BankAccountTest.java) | Tests a withdrawal |

## 4-overloaded-constructors

Two constructors and toString.

| File | What it does |
|---|---|
| [`BankAccount.java`](4-overloaded-constructors/BankAccount.java) | Account with overloaded constructors |
| [`AccountTest.java`](4-overloaded-constructors/AccountTest.java) | Prints the balance after changes |

## 5-validation-and-arrays

Input checks, copies, and finding the highest balance.

| File | What it does |
|---|---|
| [`BankAccount.java`](5-validation-and-arrays/BankAccount.java) | Rejects bad amounts and finds the highest balance |
| [`BankDemo.java`](5-validation-and-arrays/BankDemo.java) | Demo of deposits and withdrawals |
| [`AccountBalances.java`](5-validation-and-arrays/AccountBalances.java) | Fills an array of accounts and prints balances |
| [`HighestBalance.java`](5-validation-and-arrays/HighestBalance.java) | Finds the richest account in arrays and an ArrayList |

## 6-copy-method

Adds a copy method.

| File | What it does |
|---|---|
| [`BankAccount.java`](6-copy-method/BankAccount.java) | Account with factory, copy and search methods |

## 7-custom-exception

Throws an exception when money is not enough.

| File | What it does |
|---|---|
| [`InsufficientFundsException.java`](7-custom-exception/InsufficientFundsException.java) | Custom exception for a failed withdrawal |
| [`Account.java`](7-custom-exception/Account.java) | Account that throws the exception |
| [`WithdrawalTest.java`](7-custom-exception/WithdrawalTest.java) | Catches the exception |

## 8-account-lists

The same accounts in an array and in an ArrayList.

| File | What it does |
|---|---|
| [`BankAccount.java`](8-account-lists/BankAccount.java) | Simple account that holds a balance |
| [`AccountArray.java`](8-account-lists/AccountArray.java) | Stores accounts in an array and finds the highest balance |
| [`AccountArrayList.java`](8-account-lists/AccountArrayList.java) | Stores accounts in an ArrayList |

## How to run

Open a folder in the terminal, then:

```
javac *.java
java ClassName
```
