package com.codenova.bank.model;
import java.math.*;import java.time.*;import java.util.*;
public abstract class Account {
 private final String accountNumber,holderName;private BigDecimal balance;private final BigDecimal minimumBalance;private final List<Transaction> transactions=new ArrayList<>();
 protected Account(String number,String holder,BigDecimal opening,BigDecimal min){if(number==null||number.isBlank()||holder==null||holder.isBlank())throw new IllegalArgumentException("Account number and holder are required");validateMoney(opening);validateMoney(min);if(opening.compareTo(min)<0)throw new IllegalArgumentException("Opening balance is below minimum balance");accountNumber=number.trim();holderName=holder.trim();balance=opening;minimumBalance=min;}
 public static void validateMoney(BigDecimal amount){if(amount==null||amount.scale()>2||amount.signum()<0)throw new IllegalArgumentException("Amount must be non-negative with at most 2 decimal places");}
 public String getAccountNumber(){return accountNumber;}public String getHolderName(){return holderName;}public synchronized BigDecimal getBalance(){return balance;}public BigDecimal getMinimumBalance(){return minimumBalance;}public abstract String getAccountType();
 public abstract BigDecimal calculateInterest();
 public synchronized void credit(BigDecimal amount){balance=balance.add(amount);}
 public synchronized void debit(BigDecimal amount){if(balance.subtract(amount).compareTo(minimumBalance)<0)throw new IllegalStateException("Minimum balance would be violated");balance=balance.subtract(amount);}
 public synchronized void addTransaction(Transaction t){transactions.add(t);}public synchronized List<Transaction> getTransactions(){return List.copyOf(transactions);}
}
