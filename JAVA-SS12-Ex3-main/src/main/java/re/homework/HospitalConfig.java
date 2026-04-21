package re.homework;

import jakarta.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
// Đưa các thông tin như tên bệnh viện, hotline,... vào application.properties thay vì hard-code
// giúp tách riêng cấu hình và logic xử lý.
//
// Nhờ đó khi thay đổi giá trị, chỉ cần sửa file cấu hình mà không cần chỉnh sửa code.
//
// Cách làm này cũng hỗ trợ triển khai linh hoạt ở nhiều môi trường (dev, test, production)
// với các cấu hình khác nhau.
//
// Ngoài ra, việc quản lý tập trung giúp code dễ đọc, dễ bảo trì hơn và đúng với nguyên tắc
// external configuration trong Spring.
@Component
public class HospitalConfig {
    @Value("${hospital.name}")
    private String name;

    @Value("${hospital.hotline}")
    private String hotline;


    public void init( ) {
        System.out.println("Hospital Name: " + this.name);
        System.out.println("Hotline: " + this.hotline);
    }
}
