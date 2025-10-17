public class BankAccount {
    //Creating Constants
    public static final double CURRENT_ACCT_MIN_BALANCE = 10.0;
    public static final double CURRENT_ACCT_MAINTENANCE_FEE = 10.0;
    public static final double SAVINGS_ACCT_MIN_BALANCE = 10.0;
    public static final double SAVINGS_ACCT_INTEREST_RATE = 10.0;
    //Initialising member variables
    private AccountType acctType;
    private String acctID;
    private double balance;
    private int numWithdrawals;
    boolean inTheRed;
    private double minBalance;
    private double interestRate;
    private double maintenanceFee;
    private int withdrawalLimit;
    //First constructor to take in Account type and Account ID
    public BankAccount(AccountType type, String id) {
        this.acctType = type;
        this.acctID = id;
        this.balance = 0;
        this.numWithdrawals = 0;

        //Check to see if the account type is a current or savings account
        if (type == AccountType.CURRENT) {
            this.interestRate = 0;
            this.minBalance = CURRENT_ACCT_MIN_BALANCE;
            this.maintenanceFee = CURRENT_ACCT_MAINTENANCE_FEE;
            this.withdrawalLimit = -1;
        }
        else{
            this.minBalance = SAVINGS_ACCT_MIN_BALANCE;
            this.interestRate = SAVINGS_ACCT_INTEREST_RATE;
            this.maintenanceFee = 0;
        }
        //Checking to see if the account is in the red
        if (balance<minBalance){
            this.inTheRed = true;
        }
        else{
            this.inTheRed = false;
        }

    }
    //Second Constructor that takes in account type ID and the opening balance
    public BankAccount(AccountType type, String id, double openingBalance){
        this.acctType = type;
        this.acctID = id;
        this.balance = openingBalance;
        this.numWithdrawals = 0;

        if (type == AccountType.CURRENT) {
            this.interestRate = 0;
            this.minBalance = CURRENT_ACCT_MIN_BALANCE;
            this.maintenanceFee = CURRENT_ACCT_MAINTENANCE_FEE;
            this.withdrawalLimit = -1;
        }
        else{
            this.minBalance = SAVINGS_ACCT_MIN_BALANCE;
            this.interestRate = SAVINGS_ACCT_INTEREST_RATE;
            this.maintenanceFee = 0;
        }
        if (balance<minBalance){
            this.inTheRed = true;
        }
        else{
            this.inTheRed = false;
        }
    }
    //Methods created to retrieve encapsulated information
    public double getBalance() {
        return this.balance;
    }
    public AccountType getAccountType(){
        return this.acctType;
    }
    public String getAccountID(){
        return this.acctID;
    }
    public double getMinBalance(){
        return this.minBalance;
    }
    //Method used to withdraw money
    public boolean withdraw(double amount){
        //Have to include whether the withdrawal limit is -1 to make sure the withdrawal limit has an amount and is not unlimited
        if(withdrawalLimit != -1 && numWithdrawals >= withdrawalLimit){
            System.out.println("Sorry, could not perform withdrawal: Withdrawal limit exceeded.");
        return false;
        }
        else if(inTheRed){
            System.out.println("Sorry,could not perform withdrawal: Insufficient balance.");
            return false;
        }
        else{
            this.balance-= amount;
            this.numWithdrawals++;
            this.inTheRed = (balance< minBalance);
            return true;
        }
    }
    //Method to deposit money
    public void deposit(double amount){
        //Check to see if the balance is eligible
        if(amount<=0){
            System.out.println("Amount should be greater than 0");
        }
        else{
        this.balance+= amount;
        this.inTheRed = (this.balance< this.minBalance);
        }
}
//Method used to perform a Monthly maintenance check on the accounts
    public void performMonthlyMaintenance() {
        double monthlyRate = this.interestRate / 12.0;
        double earnedInterest = this.balance * monthlyRate;
        this.balance += earnedInterest;
        this.balance -= this.maintenanceFee;
        this.inTheRed = (this.balance < this.minBalance);
        this.numWithdrawals = 0;
        System.out.println("Earned interest: " + earnedInterest);
        System.out.println("Maintenance fee: " + this.maintenanceFee);
        System.out.println("Updated balance: " + this.balance);
        if (this.inTheRed) {
            System.out.println("WARNING: This account is in the red!");
        }
    }
    //Method to transfer money from one account to another
    public boolean transfer(boolean transferTo, BankAccount otherAccount, double amount) {
        if (amount <= 0) {
            System.out.println("Sorry, could not perform transfer: Amount must be greater than zero.");
            return false;
        }

        if (transferTo) {
            boolean success = this.withdraw(amount);
            if (!success) return false;
            otherAccount.deposit(amount);
            return true;
        } else {
            boolean success = otherAccount.withdraw(amount);
            if (!success) return false;
            this.deposit(amount);
            return true;
        }
    }


}


