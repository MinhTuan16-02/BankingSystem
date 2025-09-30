/**
 * Ngoại lệ được ném ra khi số tiền giao dịch không hợp lệ.
 * Ví dụ: nạp/rút với số tiền âm.
 */
public class InvalidFundingAmountException extends BankException {

    /**
     * Tạo mới ngoại lệ với số tiền không hợp lệ.
     *
     * @param amount số tiền gây ra ngoại lệ.
     */
    public InvalidFundingAmountException(double amount) {
        super(String.format("Số tiền không hợp lệ: $%.2f", amount));
    }
}
