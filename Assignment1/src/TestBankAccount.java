public class TestBankAccount {
    public static void main(String[] args) {
        // Create a savings account and a current account
        BankAccount savings = new BankAccount(AccountType.SAVINGS, "S001", 200.0);
        BankAccount current = new BankAccount(AccountType.CURRENT, "C001", 100.0);

        //INITIAL ACCOUNT
        System.out.println("Savings balance: " + savings.getBalance());
        System.out.println("Current balance: " + current.getBalance());
        System.out.println();

        // Test deposit
        savings.deposit(50);
        System.out.println("Savings balance after deposit: " + savings.getBalance());
        System.out.println();

        // Test withdrawal
        boolean success = savings.withdraw(100);
        System.out.println("Withdrawal successful? " + success);
        System.out.println("Savings balance after withdrawal: " + savings.getBalance());
        System.out.println();

        // Test monthly maintenance
        savings.performMonthlyMaintenance();
        current.performMonthlyMaintenance();
        System.out.println();

        // Test transfer
        boolean transferSuccess = savings.transfer(true, current, 50);
        System.out.println("Transfer successful? " + transferSuccess);
        System.out.println("Savings balance: " + savings.getBalance());
        System.out.println("Current balance: " + current.getBalance());
        System.out.println();

        // Show final statuses
        System.out.println("Savings in the red? " + savings.inTheRed);
        System.out.println("Current in the red? " + current.inTheRed);
    }
}


