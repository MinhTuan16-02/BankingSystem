/**
 * Lớp Customer biểu diễn khách hàng.
 * Mỗi khách hàng có thể có nhiều tài khoản.
 */

import java.util.ArrayList;
import java.util.List;

public class Customer {

    private long idNumber; // Số CMND.
    private String fullName; // Họ tên khách hàng.
    private List<Account> accountsList; // Danh sách tài khoản.

    /**
     * Khởi tạo một khách hàng mới.
     *
     * @param idNumber số CMND của khách hàng.
     * @param fullName họ tên của khách hàng.
     */
    public Customer(long idNumber, String fullName) {
        this.idNumber = idNumber;
        this.fullName = fullName;
        this.accountsList = new ArrayList<>();
    }

    /**
     * Lấy số CMND của khách hàng.
     *
     * @return số CMND.
     */
    public long getIdNumber() {
        return idNumber;
    }

    /**
     * Lấy họ tên khách hàng.
     *
     * @return họ tên.
     */
    public String getFullName() {
        return fullName;
    }

    /**
     * Thêm một tài khoản cho khách hàng.
     *
     * @param account tài khoản cần thêm.
     */
    public void addAccount(Account account) {
        accountsList.add(account);
    }

    /**
     * Xóa một tài khoản khỏi khách hàng.
     *
     * @param account tài khoản cần xóa.
     */
    public void removeAccount(Account account) {
        accountsList.remove(account);
    }

    public String getCustomerInfo() {
        return idNumber + " - " + fullName;
    }
}
