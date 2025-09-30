import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();

        // Dữ liệu khách hàng viết trực tiếp trong code
        String data = ""
                + "Nguyễn Thị A 123456789\n"
                + "1234567890 CHECKING 1000.0\n"
                + "1234567891 SAVINGS 3000.0\n"
                + "Lê Hoàng B 123456788\n"
                + "1234567892 CHECKING 5000.0\n"
                + "Hoàng Văn C 123456787\n";

        try {
            // Tạo InputStream từ chuỗi data
            InputStream input = new ByteArrayInputStream(data.getBytes(StandardCharsets.UTF_8));
            bank.readCustomerList(input);

            // In danh sách khách hàng theo số CMND
            System.out.println("=== Danh sách khách hàng theo số CMND ===");
            System.out.println(bank.getCustomersInfoByIdOrder());

            // In danh sách khách hàng theo tên
            System.out.println("=== Danh sách khách hàng theo tên ===");
            System.out.println(bank.getCustomersInfoByNameOrder());

        } catch (Exception e) {
            System.out.println("Có lỗi khi đọc dữ liệu!");
            e.printStackTrace();
        }
    }
}
