package com.codenova.bank.model;
import java.math.*;
public final class CheckingAccount extends Account {public CheckingAccount(String n,String h,BigDecimal opening,BigDecimal min){super(n,h,opening,min);}public String getAccountType(){return "CHECKING";}public BigDecimal calculateInterest(){return BigDecimal.ZERO.setScale(2);} }
