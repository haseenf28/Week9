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

    Account(int id, String accountHolderName, String address) {
        this.id = id;
        this.accountHolderName = accountHolderName;
        this.address = address;
    }

    abstract void deposit(double amount);
    abstract void withdraw(double amount);
}
public class w94 {
    
}