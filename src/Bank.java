/**
 * Lớp Bank quản lý danh sách khách hàng.
 */

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Bank {

    private List<Customer> customerList; // Danh sách khách hàng

    /**
     * Khởi tạo một ngân hàng mới với danh sách khách hàng rỗng.
     */
    public Bank() {
        this.customerList = new ArrayList<>();
    }

    /**
     * Đọc danh sách khách hàng từ luồng InputStream.
     * Định dạng mỗi dòng trong file: id,name
     */
    public void readCustomerList(InputStream input) {
        Scanner sc = new Scanner(input);
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue; // bỏ qua dòng trống
            String[] parts = line.split(",");
            if (parts.length >= 2) {
                long id = Long.parseLong(parts[0].trim());
                String name = parts[1].trim();
                customerList.add(new Customer(id, name));
            }
        }
        sc.close();
    }

    /**
     * Trả về thông tin khách hàng theo thứ tự tăng dần ID.
     */
    public String getCustomersInfoByIdOrder() {
        customerList.sort(Comparator.comparingLong(Customer::getIdNumber));
        StringBuilder sb = new StringBuilder();
        for (Customer c : customerList) {
            sb.append(c.getCustomerInfo()).append("\n");
        }
        return sb.toString();
    }

    /**
     * Trả về thông tin khách hàng theo thứ tự alphabet của tên.
     */
    public String getCustomersInfoByNameOrder() {
        customerList.sort(Comparator.comparing(Customer::getFullName));
        StringBuilder sb = new StringBuilder();
        for (Customer c : customerList) {
            sb.append(c.getCustomerInfo()).append("\n");
        }
        return sb.toString();
    }

    /**
     * Lấy danh sách khách hàng (dùng cho xử lý khác).
     */
    public List<Customer> getCustomerList() {
        return customerList;
    }
}
