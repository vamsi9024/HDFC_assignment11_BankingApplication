package com.vamsi.entities;

import com.vamsi.enums.AccountType;
import com.vamsi.exceptions.InsufficientBalanceException;
import com.vamsi.exceptions.InvalidDepositValueException;

import java.math.BigDecimal;
import java.util.Objects;

public abstract class Account {
    private String accountNo;
    private String customerId;
    private AccountType accountType;
    private BigDecimal balance;

    public Account(){}

    public Account(String accountNo, String customerId, AccountType accountType, BigDecimal balance) {
        this.accountNo = accountNo;
        this.customerId = customerId;
        this.accountType = accountType;
        this.balance = balance;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountNo='" + accountNo + '\'' +
                ", customerId='" + customerId + '\'' +
                ", accountType=" + accountType +
                ", balance=" + balance +
                '}';
    }

    @Override
    public boolean equals(Object obj){
        if(obj==null){
            return false;
        }
        if(getClass()!=obj.getClass()){
            return false;
        }
        Account account=(Account) obj;
        return Objects.equals(accountNo,account.accountNo);
    }

    @Override
    public int hashCode(){
        return Objects.hash(accountNo);
    }

    public synchronized void deposit(BigDecimal amount)  {
        if(amount.compareTo(BigDecimal.valueOf(0))<=0){
            throw new InvalidDepositValueException("Deposit value must be greater than Zero");
        }

        this.balance=this.balance.add(amount);
    }

    public synchronized void withdraw(BigDecimal amount){
        if(this.balance.compareTo(amount)<0){
            throw new InsufficientBalanceException("Insufficient Balance to withdraw the amount");
        }
        this.balance=this.balance.subtract(amount);
    }

    public abstract BigDecimal getInterestRate();
    public abstract BigDecimal getMinimumBalance();

    public BigDecimal calculateInterest(){
        return balance.multiply(getInterestRate()).divide(new BigDecimal(100));
    }






}
