import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EventApp {
    // Định nghĩa Formatter chuẩn (khớp với hình ảnh mô tả)
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        List<Event> events = new ArrayList<>();

        while (true) {
            System.out.println("Nhập tên sự kiện (hoặc 'exit' để thoát):");
            String name = scanner.nextLine().trim();

            // Kiểm tra chuỗi rỗng
            if (name.isEmpty()) {
                System.out.println("Can not enter empty string");
                continue;
            }

            // Lệnh thoát
            if (name.equalsIgnoreCase("exit")) {
                break;
            }

            // Nhập thời gian với helper method xử lý ngoại lệ
            LocalDateTime startDate = inputDateTime("Nhập thời gian bắt đầu (dd-MM-yyyy HH:mm):");
            LocalDateTime endDate = inputDateTime("Nhập thời gian kết thúc (dd-MM-yyyy HH:mm):");

            // Tạo và lưu sự kiện
            events.add(new Event(name, startDate, endDate));
        }

        System.out.println("Danh sách sự kiện:");
        // Java 8: Sử dụng Iterable.forEach và Method Reference để in danh sách
        events.forEach(System.out::println);
        
        /* // Tuỳ chọn bổ sung (Hiển thị thêm trạng thái sự kiện nếu cần thiết)
        // System.out.println("\nTrạng thái các sự kiện:");
        // events.forEach(e -> System.out.println("- " + e.getName() + " : " + e.getStatus())); 
        */
    }

    /**
     * Phương thức hỗ trợ nhập liệu và vòng lặp bắt lỗi định dạng (Yêu cầu 5)
     */
    private static LocalDateTime inputDateTime(String prompt) {
        while (true) {
            System.out.println(prompt);
            String input = scanner.nextLine().trim();
            try {
                // Thử parse chuỗi người dùng nhập thành LocalDateTime
                return LocalDateTime.parse(input, FORMATTER);
            } catch (DateTimeParseException e) {
                // Bắt lỗi sai định dạng và in thông báo khớp với ảnh mẫu
                System.out.println("Enter not valid date");
            }
        }
    }
}