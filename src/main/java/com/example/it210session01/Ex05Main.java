package com.example.it210session01;


import com.example.it210session01.config.AppConfig;
import com.example.it210session01.model.SystemConfig;
import org.jboss.weld.context.ApplicationContext;

public class Ex05Main {
    public static void main(String[] args) {
        System.out.println("=== Ex05: Khởi tạo Bean bằng Annotation ===\n");
        System.out.println("=== Khởi tạo Spring Container bằng Annotation ===\n");
`
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("\n=== Container đã khởi tạo thành công ===\n");

        SystemConfig config = context.getBean(SystemConfig.class);

        System.out.println("=== Thông tin Cyber Center ===");
        System.out.println("Chi nhánh: " + config.getBranchName());
        System.out.println("Giờ mở cửa: " + config.getOpeningHour());
        System.out.println("\nBean toàn bộ: " + config);

        ((AnnotationConfigApplicationContext) context).close();
        System.out.println("\n=== Container đã đóng ===");
    }
}
