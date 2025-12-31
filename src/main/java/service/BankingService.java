package service;

import model.Account;
import model.Loan;

public interface BankingService {
    void withdraw( Account account, double cash);
    void deposit( Account account, double cash);
    void transfer(Account sender, Account receiver, double cash);
    void showBalance(Account account);
    Loan applyLoan(Account account, double amount, double interestRate, int months);
    void approveLoan(Loan loan);
    void payLoanInstallment(Loan loan, double amount);
}
