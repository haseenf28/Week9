/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.weeek9;

/**
 *
 * @author HP
 */
abstract class Account {
    int id;
    String accountHolderName;
    String address;
xc
    Account(int id, String accountHolderName, String address) {
        this.id = id;
        this.accountHolderName = accountHolderName;
        this.address = address;
    }

    abstract void deposit(double amount);
    abstract void withdraw(double amount);
}

class Saving extends Account {
    double minBalance;

    Saving(int id, String name, String address, double minBalance) {
        super(id, name, address);
        this.minBalance = minBalance;
    }

    @Override
    void deposit(double amount) {
        System.out.println("Deposited into Saving Account: " + amount);
    }

    @Override
    void withdraw(double amount) {
        if (amount > minBalance) {
            System.out.println("Withdrawal exceeds minimum balance limit!");
        } else {
            System.out.println("Withdrawn from Saving Account: " + amount);
        }
    }

    void display() {
        System.out.println("Saving Account - ID: " + id + ", Name: " + accountHolderName + ", Min Balance: " + minBalance);
    }
}

class Current extends Account {
    double maxWithdrawLimit;

    Current(int id, String name, String address, double maxWithdrawLimit) {
        super(id, name, address);
        this.maxWithdrawLimit = maxWithdrawLimit;
    }

    @Override
    void deposit(double amount) {
        System.out.println("Deposited into Current Account: " + amount);
    }

    @Override
    void withdraw(double amount) {
        if (amount > maxWithdrawLimit) {
            System.out.println("Withdrawal exceeds maximum limit!");
        } else {
            System.out.println("Withdrawn from Current Account: " + amount);
        }
    }

    void display() {
        System.out.println("Current Account - ID: " + id + ", Name: " + accountHolderName + ", Max Withdraw Limit: " + maxWithdrawLimit);
    }
}

public class w95 {
    public static void main(String[] args) {
        Saving s = new Saving(1, "Alice", "New York", 500);
        Current c = new Current(2, "Bob", "California", 10000);

        s.deposit(1000);
        s.withdraw(400);
        s.display();

        System.out.println();

        c.deposit(5000);
        c.withdraw(12000);
        c.display();
    }
}
