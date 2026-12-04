package com.codenova.bank.model;
import java.math.*;import java.time.*;
public record Transaction(LocalDateTime timestamp,String type,String accountNumber,String relatedAccount,BigDecimal amount,BigDecimal balanceAfter,String description) {public Transaction{if(timestamp==null||type==null||accountNumber==null||amount==null||balanceAfter==null)throw new IllegalArgumentException("Transaction fields are required");}}
