package com.vamsi.entities;

import com.vamsi.enums.AccountType;
import com.vamsi.enums.TransactionType;

import java.math.BigDecimal;

public class CurrentAccount extends Account{

    public static final BigDecimal interest_rate=new BigDecimal(4);
    public static final BigDecimal minimum_balance=new BigDecimal(0);


    public CurrentAccount(String accountNo, String customerId, BigDecimal balance) {
        super(accountNo, customerId, AccountType.CURRENT, balance);
    }

    public CurrentAccount() {
        super();
        setAccountType(AccountType.CURRENT);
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
            return "CurrentAccount{" +
                    "accountNo='" + getAccountNo() + '\'' +
                    ", customerId='" + getCustomerId() + '\'' +
                    ", accountType=" + getAccountType() +
                    ", balance=" + getBalance() +
                    '}';

    }
}
