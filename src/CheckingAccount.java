public class CheckingAccount extends Account {

    public CheckingAccount(long accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void deposit(double amount) throws BankException {
        double oldBalance = balance;
        doDepositing(amount);
        addTransaction(new Transaction(
                Transaction.TYPE_DEPOSIT_CHECKING,
                amount, oldBalance, balance
        ));
    }

    @Override
    public void withdraw(double amount) throws BankException {
        double oldBalance = balance;
        doWithdrawing(amount);
        addTransaction(new Transaction(
                Transaction.TYPE_WITHDRAW_CHECKING,
                amount, oldBalance, balance
        ));
    }
}
