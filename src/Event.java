import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Event {
    private String name;
    private LocalDateTime startDate;
    private LocalDateTime endDate;

    public Event(String name, LocalDateTime startDate, LocalDateTime endDate) {
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getName() {
        return name;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }

    // Yêu cầu 3: Kiểm tra trạng thái sự kiện bằng LocalDateTime
    public String getStatus() {
        LocalDateTime now = LocalDateTime.now();
        if (now.isBefore(startDate)) {
            return "Sắp tới";
        } else if (now.isAfter(endDate)) {
            return "Đã qua";
        } else {
            return "Đang diễn ra";
        }
    }

    @Override
    public String toString() {
        // Format ngày giờ khi in ra để khớp với kết quả mong muốn trong ảnh
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        return "Event{" +
                "name='" + name + '\'' +
                ", startDate=" + startDate.format(formatter) +
                ", endDate=" + endDate.format(formatter) +
                '}';
    }
}