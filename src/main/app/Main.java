package main.app;

import main.util.DatabaseInitializer;
import resources.view.LoginView;
import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        // 1. Thiết lập giao diện đẹp hơn (Look and Feel)
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 2. Khởi tạo dữ liệu mẫu (Tạo tài khoản admin/123 nếu chưa có)
        DatabaseInitializer.init();

        // 3. Chạy giao diện Đăng nhập trên luồng sự kiện Swing
        SwingUtilities.invokeLater(() -> {
            LoginView loginView = new LoginView();
            loginView.setVisible(true);
        });
    }
}
