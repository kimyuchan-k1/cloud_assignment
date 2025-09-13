package model;

public class Account {
    private int balance;

    public Account(int balance) {
        this.balance = balance;
    }

    // 금액이 계좌 잔액 이상일 경우 출금
    public synchronized boolean withdraw(int amount) {
        if (balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }

    // 입금
    public synchronized void deposit(int amount) {
        balance += amount;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }
}
