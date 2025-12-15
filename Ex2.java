import java.util.Scanner;
import java.util.regex.Pattern;
public class Ex2 {
    private static String fullName = "";
    private static String email = "";
    private static String phoneNumber = "";
    private static String password = "";
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n**************** QUẢN LÝ NGƯỜI DÙNG ****************");
            System.out.println("1. Nhập thông tin người dùng");
            System.out.println("2. Chuẩn hóa họ tên");
            System.out.println("3. Kiểm tra email hợp lệ");
            System.out.println("4. Kiểm tra số điện thoại hợp lệ");
            System.out.println("5. Kiểm tra mật khẩu hợp lệ");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(">> Vui lòng nhập số!");
                continue;
            }
            switch (choice) {
                case 1:
                    inputUserInfo(scanner);
                    break;
                case 2:
                    normalizeName();
                    break;
                case 3:
                    checkEmail();
                    break;
                case 4:
                    checkPhone();
                    break;
                case 5:
                    checkPassword();
                    break;
                case 6:
                    System.out.println("Đã thoát chương trình.");
                    scanner.close();
                    return;
                default:
                    System.out.println(">> Lựa chọn không hợp lệ.");
            }
        }
    }
    public static void inputUserInfo(Scanner scanner) {
        System.out.print("Nhập họ và tên: ");
        fullName = scanner.nextLine();

        System.out.print("Nhập email: ");
        email = scanner.nextLine();

        System.out.print("Nhập số điện thoại: ");
        phoneNumber = scanner.nextLine();

        System.out.print("Nhập mật khẩu: ");
        password = scanner.nextLine();

        System.out.println(">> Đã lưu thông tin tạm thời.");
    }
    public static void normalizeName() {
        if (fullName.isEmpty()) {
            System.out.println(">> Chưa có dữ liệu họ tên. Vui lòng nhập trước (Chọn 1).");
            return;
        }
        String[] words = fullName.trim().split("\\s+"); // Tách chuỗi dựa trên khoảng trắng
        StringBuilder normalized = new StringBuilder();

        for (String word : words) {
            if (word.length() > 0) {
                String firstChar = word.substring(0, 1).toUpperCase();
                String restChars = word.substring(1).toLowerCase();
                normalized.append(firstChar).append(restChars).append(" ");
            }
        }
        fullName = normalized.toString().trim();
        System.out.println(">> Họ tên sau khi chuẩn hóa: " + fullName);
    }
    public static void checkEmail() {
        if (email.isEmpty()) {
            System.out.println(">> Chưa có dữ liệu email.");
            return;
        }
        String emailRegex = "^[a-zA-Z0-9._]+@[a-zA-Z0-9.]+\\.[a-zA-Z]{2,6}$";
        if (email.matches(emailRegex)) {
            System.out.println(">> Email hợp lệ.");
        } else {
            System.out.println(">> Email KHÔNG hợp lệ.");
        }
    }
    public static void checkPhone() {
        if (phoneNumber.isEmpty()) {
            System.out.println(">> Chưa có dữ liệu số điện thoại.");
            return;
        }
        String phoneRegex = "^0\\d{9}$";

        if (phoneNumber.matches(phoneRegex)) {
            System.out.println(">> Số điện thoại hợp lệ.");
        } else {
            System.out.println(">> Số điện thoại KHÔNG hợp lệ (Phải bắt đầu bằng 0 và có 10 số).");
        }
    }
    public static void checkPassword() {
        if (password.isEmpty()) {
            System.out.println(">> Chưa có dữ liệu mật khẩu.");
            return;
        }
        String passRegex = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%!^&+=]).{8,}$";

        if (password.matches(passRegex)) {
            System.out.println(">> Mật khẩu hợp lệ.");
        } else {
            System.out.println(">> Mật khẩu KHÔNG hợp lệ (Cần 8 ký tự, chữ hoa, thường, số và ký tự đặc biệt).");
        }
    }
}