package org.example.basic.c08_oop;

public class ClassesExercise {
    public static void main(String[] args) {
        demo();
    }

    public static void demo() {
        BankAccount account = new BankAccount("001", 100);
        account.deposit(50);
        account.withdraw(30);

        System.out.println();
        System.out.println("== Classes Exercise ==");
        System.out.println(account.summary());
    }

    static class BankAccount {
        private final String number;
        private double balance;

        BankAccount(String number, double initialBalance) {
            this.number = number;
            this.balance = initialBalance;
        }

        void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
            }
        }

        void withdraw(double amount) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
            }
        }

        String summary() {
            return "Cuenta " + number + " tiene saldo " + balance;
        }
    }
}