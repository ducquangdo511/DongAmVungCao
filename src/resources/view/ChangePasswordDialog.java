package resources.view;

import main.controllers.AuthController;
import main.services.impl.UserServiceImpl;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ChangePasswordDialog extends JDialog {
    private JPasswordField txtCurrentPass;
    private JPasswordField txtNewPass;
    private JPasswordField txtConfirmPass;
    private JButton btnConfirm;
    private JButton btnCancel;
    
    private final AuthController authController;
    private final String currentUsername; // Để biết đang đổi mật khẩu cho ai

    public ChangePasswordDialog(Frame parent, String username) {
        super(parent, "Đổi Mật Khẩu", true); // true để kích hoạt Modal
        this.currentUsername = username;
        this.authController = new AuthController(new UserServiceImpl());
        
        initComponent();
        addEvents();
    }

    private void initComponent() {
        setSize(400, 320);
        setLocationRelativeTo(getOwner());
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(new EmptyBorder(20, 25, 20, 25));
        mainPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 0, 8, 0);

        // --- Cấu trúc Input Form ---
        Font labelFont = new Font("Segoe UI", Font.BOLD, 13);
        Font inputFont = new Font("Segoe UI", Font.PLAIN, 14);

        // 1. Mật khẩu hiện tại
        gbc.gridy = 0;
        JLabel lblCurrent = new JLabel("Mật khẩu hiện tại:");
        lblCurrent.setFont(labelFont);
        mainPanel.add(lblCurrent, gbc);

        gbc.gridy = 1;
        txtCurrentPass = new JPasswordField(20);
        txtCurrentPass.setFont(inputFont);
        txtCurrentPass.setPreferredSize(new Dimension(300, 35));
        mainPanel.add(txtCurrentPass, gbc);

        // 2. Mật khẩu mới
        gbc.gridy = 2;
        JLabel lblNew = new JLabel("Mật khẩu mới:");
        lblNew.setFont(labelFont);
        mainPanel.add(lblNew, gbc);

        gbc.gridy = 3;
        txtNewPass = new JPasswordField(20);
        txtNewPass.setFont(inputFont);
        txtNewPass.setPreferredSize(new Dimension(300, 35));
        mainPanel.add(txtNewPass, gbc);

        // 3. Xác nhận mật khẩu mới
        gbc.gridy = 4;
        JLabel lblConfirm = new JLabel("Xác nhận lại mật khẩu mới:");
        lblConfirm.setFont(labelFont);
        mainPanel.add(lblConfirm, gbc);

        gbc.gridy = 5;
        txtConfirmPass = new JPasswordField(20);
        txtConfirmPass.setFont(inputFont);
        txtConfirmPass.setPreferredSize(new Dimension(300, 35));
        mainPanel.add(txtConfirmPass, gbc);

        // --- Hàng Nút Bấm Chức Năng ---
        gbc.gridy = 6;
        gbc.insets = new Insets(15, 0, 0, 0);
        JPanel pnlButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        pnlButtons.setBackground(Color.WHITE);

        btnCancel = new JButton("Hủy bỏ");
        btnCancel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        btnConfirm = new JButton("Xác nhận");
        btnConfirm.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnConfirm.setBackground(new Color(230, 126, 34)); // Đồng bộ màu cam thương hiệu
        btnConfirm.setForeground(Color.WHITE);
        btnConfirm.setFocusPainted(false);

        pnlButtons.add(btnCancel);
        pnlButtons.add(btnConfirm);
        mainPanel.add(pnlButtons, gbc);

        add(mainPanel);
    }

    private void addEvents() {
        btnCancel.addActionListener(e -> dispose());

        btnConfirm.addActionListener(e -> {
            String currentPass = new String(txtCurrentPass.getPassword());
            String newPass = new String(txtNewPass.getPassword());
            String confirmPass = new String(txtConfirmPass.getPassword());

            // Kiểm tra dữ liệu rỗng đầu vào cơ bản
            if (currentPass.isEmpty() || newPass.isEmpty() || confirmPass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ tất cả các trường dữ liệu!", "Thông báo", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // TRƯỜNG HỢP 2: Kiểm tra trùng khớp mật khẩu mới
            if (!newPass.equals(confirmPass)) {
                JOptionPane.showMessageDialog(this, "Mật khẩu mới và Xác nhận mật khẩu không trùng khớp!", "Lỗi xác nhận", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Gọi Controller xử lý nghiệp vụ & kiểm tra TRƯỜNG HỢP 1 (Mật khẩu cũ đúng/sai)
            // Lưu ý: Bạn cần bổ sung hàm handleChangePassword này vào AuthController của bạn
            boolean isSuccess = authController.handleChangePassword(this, currentUsername, currentPass, newPass);

            if (isSuccess) {
                JOptionPane.showMessageDialog(this, "Đổi mật khẩu thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                dispose(); // Đóng hộp thoại
            }
        });
    }
}