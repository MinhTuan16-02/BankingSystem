import java.util.ArrayList;
import java.util.List;

public abstract class Account {

    public static final String CHECKING = "CHECKING";
    public static final String SAVINGS = "SAVINGS";

    protected long accountNumber;
    protected double balance;
    protected List<Transaction> transactionList;

    // Constructor
    public Account() {
        this.transactionList = new ArrayList<>();
    }

    public Account(long accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.transactionList = new ArrayList<>();
    }

    // Getter
    public long getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    // Xử lý nạp tiền chung
    protected void doDepositing(double amount) throws BankException {
        if (amount <= 0) {
            throw new InvalidFundingAmountException(amount);
        }
        balance += amount;
    }

    // Xử lý rút tiền chung
    protected void doWithdrawing(double amount) throws BankException {
        if (amount <= 0) {
            throw new InvalidFundingAmountException(amount);
        }
        if (balance < amount) {
            throw new InsufficientFundsException(amount);
        }
        balance -= amount;
    }

    // Abstract methods
    public abstract void deposit(double amount) throws BankException;

    public abstract void withdraw(double amount) throws BankException;

    // Lịch sử giao dịch
    public String getTransactionHistory() {
        StringBuilder sb = new StringBuilder();
        sb.append("Lịch sử giao dịch của tài khoản ").append(accountNumber).append(":\n");
        for (Transaction t : transactionList) {
            sb.append(t.getTransactionSummary()).append("\n");
        }
        return sb.toString();
    }

    // Thêm giao dịch vào lịch sử
    protected void addTransaction(Transaction transaction) {
        transactionList.add(transaction);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Account)) return false;
        Account other = (Account) obj;
        return this.accountNumber == other.accountNumber;
    }
}
