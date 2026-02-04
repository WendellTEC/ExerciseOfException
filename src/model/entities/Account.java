package model.entities;

import model.exceptions.InsufficientBalanceException;
import model.exceptions.WithdrawLimitExceededException;

public class Account {
    private Integer numberAccount;
    private String holder;
    private Double balance;
    private Double withdrawLimit;

    public Account(Integer numberAccount, String holder, Double balance, Double withdrawLimit) {
        this.numberAccount = numberAccount;
        this.holder = holder;
        this.balance = balance;
        this.withdrawLimit = withdrawLimit;
    }

    public Double getBalance() {
        return balance;
    }

    public String getHolder() {
        return holder;
    }

    public Integer getNumberAccount() {
        return numberAccount;
    }

    public Double getWithdrawLimit() {
        return withdrawLimit;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        validateWithdraw(amount);
        balance -= amount;
    }

    private void validateWithdraw(double amount) {
        if (amount <= 0) {
         throw new IllegalArgumentException("Withdraw error: amount must be positive");
        }
        if (amount > getWithdrawLimit()) {
            throw new WithdrawLimitExceededException("Withdraw error: Amount exceededs withdraw limit");
        }
        if (amount > getBalance()) {
            throw new InsufficientBalanceException("Withdraw error: Insufficient balance");
        }
    }
}
