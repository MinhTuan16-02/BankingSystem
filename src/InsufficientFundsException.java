/**
 * Ngoại lệ được ném ra khi số dư tài khoản không đủ
 * để thực hiện một giao dịch rút tiền.
 */
public class InsufficientFundsException extends BankException {

    /**
     * Tạo mới ngoại lệ với số tiền giao dịch vượt quá số dư.
     *
     * @param amount số tiền không thể rút do vượt quá số dư.
     */
    public InsufficientFundsException(double amount) {
        super("Số dư tài khoản không đủ $" + amount + " để thực hiện giao dịch");
    }
}
