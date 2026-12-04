package com.codenova.bank.exception;
public class AccountNotFoundException extends Exception {public AccountNotFoundException(String number){super("Account not found: "+number);}}
