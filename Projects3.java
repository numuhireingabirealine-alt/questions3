/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.student.projects3;

/**
 *
 * @author PC
 */
class BankAccount {
    String accountHolder;
    double balance;

    void deposit(double amount) {
        balance = balance + amount;
    }

    void displayBalance() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}

public class Projects3 {
    public static void main(String[] args) {

        BankAccount account1 = new BankAccount();

        account1.accountHolder = "Aline";
        account1.balance = 5000;

        account1.deposit(2000);

        account1.displayBalance();
    }
}