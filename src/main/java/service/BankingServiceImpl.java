package service;

import model.Account;
import model.Loan;

public class BankingServiceImpl implements  BankingService {
    @Override
    public void withdraw(Account account, double cash) {
        if(cash <= 0 || cash > account.getCash()) {
            throw  new RuntimeException("Invalid cash amount , please check your balance");
        }
       account.setCash(account.getCash() - cash);
    }

    @Override
    public void deposit(Account account, double cash) {
        if(cash <= 0) {
            throw  new RuntimeException("Invalid cash amount");

        }
      account.setCash(account.getCash() + cash);
    }

    @Override
    public void transfer(Account sender, Account receiver, double cash) {
        withdraw(sender,cash);
        deposit(receiver, cash);
    }

    @Override
    public void showBalance(Account account) {
        System.out.println("======================");
        System.out.println("Account" + account.getAccountNumber());
        System.out.println("Balance" + account.getCash());
    }

    @Override
    public Loan applyLoan(Account account, double amount, double interestRate, int months) {
        if (amount <= 0) {
            throw  new RuntimeException("Invalid amount , please check your balance");
        }
        Loan loan = new Loan(amount, interestRate, months, account);
        loan.setStatus("Pending");

        return loan;
    }

    @Override
    public void approveLoan(Loan loan) {
        loan.setStatus("Approved");

        Account borrower = loan.getBorrower();
        borrower.setCash(borrower.getCash() + loan.getLoanAmount());

    }

    @Override
    public void payLoanInstallment(Loan loan, double amount) {
        if (amount <= 0 || amount > loan.getRemainingBalance()) {
            throw new RuntimeException("Invalid installment amount");
        }
        loan.setRemainingBalance(loan.getRemainingBalance() - amount);
    }

}
