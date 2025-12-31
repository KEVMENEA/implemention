package model;

import lombok.Data;

@Data
public class Loan {
    private Integer id;
    private Double loanAmount;
    private Double interestRate;
    private Integer durationMonths;
    private Double remainingBalance;
    private String status;
    private Account borrower;

    public Loan(double amount, double interestRate, int months, Account account) {
        this.loanAmount = amount;
        this.interestRate = interestRate;
        this.durationMonths = months;
        this.remainingBalance = amount;
        this.borrower = account;

    }
}
