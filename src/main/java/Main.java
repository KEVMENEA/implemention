import model.Account;
import model.Customer;
import model.Loan;
import service.BankingService;
import service.BankingServiceImpl;

public class Main {

    public static void main(String[] args) {

        BankingService bankingService = new BankingServiceImpl();

        // Create customer
        Customer customer = new Customer();
        customer.setId(1);
        customer.setUserName("James");

        // Create accounts
        Account account1 = new Account();
        account1.setAccountNumber("1111-2222-3333-4444");
        account1.setCash(1000.0);

        Account account2 = new Account();
        account2.setAccountNumber("5555-6666-7777-8888");
        account2.setCash(500.0);

        // Assign accounts to customer
        customer.getAccounts().add(account1);
        customer.getAccounts().add(account2);

        System.out.println("Customer Name     : " + customer.getUserName());
        System.out.println("  Account 1 = " + account1.getAccountNumber());
        System.out.println("  Account 2 = " + account2.getAccountNumber());
        System.out.println();

        // Loan on Account 1
        System.out.println(">>> Customer can take loan using Account 1");
        Loan loan = bankingService.applyLoan(account1, 2000.0, 0.1, 12);

        bankingService.approveLoan(loan);

        System.out.println("Loan Status       : " + loan.getStatus());
        System.out.println("Loan Amount       : " + loan.getLoanAmount());
        System.out.println("Loan Borrower Acc : " + loan.getBorrower().getAccountNumber());
        System.out.println("Account 1 Balance : " + account1.getCash());
        System.out.println();

        // Pay installment
        bankingService.payLoanInstallment(loan, 300.0);

        System.out.println("After installment payment:");
        System.out.println("Remaining Loan Balance : " + loan.getRemainingBalance());
        System.out.println("Account 1 Balance      : " + account1.getCash());
        System.out.println("Account 2 Balance      : " + account2.getCash());
    }
}
