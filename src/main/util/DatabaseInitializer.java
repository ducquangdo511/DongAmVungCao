package main.util;

import main.model.User.Role;
import main.dao.UserDAO;
import main.model.User.User;
import java.util.List;

public class DatabaseInitializer {

    public static void init() {
        UserDAO userDAO = new UserDAO();
        List<User> allUsers = userDAO.getAll();

        // Tìm xem đã có tài khoản "admin" trong file chưa
        User existingAdmin = null;
        for (User u : allUsers) {
            if (u.getUsername().equals("admin")) {
                existingAdmin = u;
                break;
            }
        }

        if (existingAdmin != null) {
            // TÀI KHOẢN ĐÃ TỒN TẠI -> KHÔNG LÀM GÌ CẢ ĐỂ BẢO TOÀN QUYỀN (ROLE)
            System.out.println("Tài khoản admin đã tồn tại. Bỏ qua khởi tạo.");
        } else {
            // Nếu chưa có, khởi tạo tài khoản Admin mặc định
            System.out.println("Đang khởi tạo tài khoản Admin mặc định...");
            
            // Sử dụng hàm băm mật khẩu cho mật khẩu mặc định "123456"
            String defaultHashedPassword = SecurityUtil.hashSHA256("123456");
            
            User admin = new User(
                1, 
                "admin", 
                defaultHashedPassword, // Truyền mật khẩu đã băm vào Entity
                "Quản trị viên hệ thống", 
                "admin@haui.edu.vn", 
                "ADMIN001", 
                Role.ADMIN, // Đảm bảo role chuẩn là ADMIN
                null
            );
            userDAO.save(admin);
            System.out.println("Khởi tạo mới hoàn tất!");
        }
    }
}