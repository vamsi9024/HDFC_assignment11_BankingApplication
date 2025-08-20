package com.vamsi.entities;

import com.vamsi.enums.AccountType;

import java.math.BigDecimal;

public class SavingsAccount extends Account{

    public static final BigDecimal interest_rate=new BigDecimal(6);
    public static final BigDecimal minimum_balance=new BigDecimal(1000);

    public SavingsAccount(String accountNo, String customerId, BigDecimal balance) {
        super(accountNo, customerId, AccountType.SAVINGS, balance);
    }

    public SavingsAccount() {
        super();
        setAccountType(AccountType.SAVINGS);
    }

    @Override
    public BigDecimal getInterestRate() {
        return interest_rate;
    }

    @Override
    public BigDecimal getMinimumBalance() {
        return minimum_balance;
    }

    @Override
    public String toString() {
        return "SavingsAccount{" +
                "accountNo='" + getAccountNo() + '\'' +
                ", customerId='" + getCustomerId() + '\'' +
                ", accountType=" + getAccountType() +
                ", balance=" + getBalance() +
                '}';

    }
}
