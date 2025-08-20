package com.vamsi.entities;

import com.vamsi.enums.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class Transaction {

    private String transcationId;
    private BigDecimal amount;
    private String accountNo;
    private LocalDateTime timestamp;
    private TransactionType transactionType;
    private String toAccountNo;


    public Transaction(String transcationId, BigDecimal amount, String accountNo, LocalDateTime timestamp, TransactionType transactionType) {
        this.transcationId = transcationId;
        this.amount = amount;
        this.accountNo = accountNo;
        this.timestamp = timestamp;
        this.transactionType = transactionType;
    }

    public Transaction(String transcationId, BigDecimal amount, String accountNo, LocalDateTime timestamp, TransactionType transactionType,String toAccountNo) {
        this.transcationId = transcationId;
        this.amount = amount;
        this.accountNo = accountNo;
        this.timestamp = timestamp;
        this.transactionType = transactionType;
        this.toAccountNo=toAccountNo;
    }

    public String getTranscationId() {
        return transcationId;
    }

    public void setTranscationId(String transcationId) {
        this.transcationId = transcationId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public String getToAccountNo() {
        return toAccountNo;
    }

    public void setToAccountNo(String toAccountNo) {
        this.toAccountNo = toAccountNo;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "transcationId='" + transcationId + '\'' +
                ", amount=" + amount +
                ", accountNo='" + accountNo + '\'' +
                ", timestamp=" + timestamp +
                ", transactionType=" + transactionType +
                '}';
    }

    @Override
    public boolean equals(Object obj){
        if(obj==null){
            return false;
        }

        if(this==obj){
            return true;
        }
        Transaction transaction=(Transaction) obj;
        return Objects.equals(transcationId,transaction.transcationId);
    }

    @Override
    public int hashCode(){
        return Objects.hash(transcationId);
    }




}
