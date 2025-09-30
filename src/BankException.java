/**
 * Lớp BankException đại diện cho các ngoại lệ xảy ra trong hệ thống ngân hàng.
 * Đây là lớp cha của các ngoại lệ cụ thể khác như InvalidFundingAmountException
 * và InsufficientFundsException.
 */
public class BankException extends Exception {

    /**
     * Tạo mới một ngoại lệ ngân hàng với thông điệp chi tiết.
     *
     * @param message thông điệp mô tả ngoại lệ.
     */
    public BankException(String message) {
        super(message);
    }
}
