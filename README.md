[README.md](https://github.com/user-attachments/files/35872675/README.md)
# Bank Transaction & Account Manager

A Java 17+ console application implementing CodeNova Batch 02 Task 2. It supports savings/checking accounts, validated deposits and withdrawals, atomic transfers, custom business exceptions and chronological CSV statements.

## Features
- Encapsulated `SavingsAccount` and `CheckingAccount` models.
- `BigDecimal` currency arithmetic (never floating-point money).
- Deposits, withdrawals and inter-account transfers.
- Savings minimum-balance and interest rules; checking minimum-balance rules.
- `InsufficientFundsException` and `AccountNotFoundException`.
- Transaction history with timestamps and CSV statement export.
- Sample account dataset and repeatable console demonstration.

## Requirements
- JDK 17 or newer; no external libraries.

## Run
```bash
javac -d out $(find src -name "*.java")
java -cp out com.codenova.bank.ui.Main
```
PowerShell:
```powershell
Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName } | Set-Content sources.txt
javac -d out @sources.txt
java -cp out com.codenova.bank.ui.Main
```

Run from the project root. The program loads `data/accounts.csv`, performs a sample deposit, withdrawal and transfer, then exports `output/statement.csv`.

## Validation and transfer safety
- Amounts must be positive and have at most two decimal places.
- A withdrawal cannot violate the account's configured minimum balance.
- A savings account earns the configured annual interest rate; interest is calculated separately from transaction activity.
- Transfers validate both accounts and available funds before changing either balance. Both balance changes are performed under a single service-level lock, and transaction entries are written only after both updates succeed.
- The in-memory transfer is atomic for this single-process demonstration; it is not a multi-user database transaction or a production banking system.

## Project structure
```text
src/com/codenova/bank/
  model/       Account, SavingsAccount, CheckingAccount, Transaction
  exception/  InsufficientFundsException, AccountNotFoundException
  service/    BankService
  repository/ AccountRepository
  ui/         Main
 data/          accounts.csv
 output/        generated statement.csv
```

## Demo


https://github.com/user-attachments/assets/fcb384f1-3d62-4dbc-bf88-0bba813adec6


