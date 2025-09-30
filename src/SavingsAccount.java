public class SavingsAccount extends Account {

    public SavingsAccount(long accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void deposit(double amount) throws BankException {
        double oldBalance = balance;
        doDepositing(amount);
        addTransaction(new Transaction(
                Transaction.TYPE_DEPOSIT_SAVINGS,
                amount, oldBalance, balance
        ));
    }

    @Override
    public void withdraw(double amount) throws BankException {
        if (amount > 1000) {
            throw new BankException("Số tiền rút tối đa cho mỗi giao dịch tiết kiệm là $1000");
        }
        if (balance - amount < 5000) {
            throw new BankException("Tài khoản tiết kiệm phải duy trì tối thiểu $5000 sau khi rút");
        }
        double oldBalance = balance;
        doWithdrawing(amount);
        addTransaction(new Transaction(
                Transaction.TYPE_WITHDRAW_SAVINGS,
                amount, oldBalance, balance
        ));
    }
}
