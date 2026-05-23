package resources.view;

import main.controllers.AuthController;
import main.model.User.User;
import main.services.impl.UserServiceImpl;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class AccountView extends JPanel {

    public AccountView() {
        setLayout(new BorderLayout(15, 15));
        setBorder(new EmptyBorder(30, 40, 30, 40));
        setBackground(new Color(245, 246, 250)); // Màu nền xám nhạt hệ thống

        initTitle();
        initAccountCard();
    }

    private void initTitle() {
        JPanel pnlTitle = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlTitle.setOpaque(false);
        
        JLabel lblTitle = new JLabel("Thông Tin Tài Khoản");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitle.setForeground(new Color(44, 62, 80));
        
        pnlTitle.add(lblTitle);
        add(pnlTitle, BorderLayout.NORTH);
    }

    private void initAccountCard() {
        User currentUser = AuthController.currentUser;
        
        JPanel cardPanel = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 15, 15));
                g2.dispose();
            }
        };
        cardPanel.setOpaque(false);
        cardPanel.setBorder(new EmptyBorder(30, 30, 30, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 15, 12, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
        Font valueFont = new Font("Segoe UI", Font.PLAIN, 14);
        Color labelColor = new Color(127, 140, 141);
        Color valueColor = new Color(44, 62, 80);

        String username = (currentUser != null) ? currentUser.getUsername() : "Chưa đăng nhập";
        String fullName = (currentUser != null) ? currentUser.getFullName() : "N/A";
        String roleName = (currentUser != null) ? currentUser.getRole().toString() : "N/A";
        String email = (currentUser != null) ? currentUser.getEmail() : "N/A";

        String[] labels = {"Tên tài khoản:", "Họ và tên:", "Vai trò hệ thống:", "Email liên hệ:"};
        String[] values = {username, fullName, roleName, email};

        int rowIndex = 0;
        for (int i = 0; i < labels.length; i++) {
            gbc.gridy = i;
            
            gbc.gridx = 0; gbc.weightx = 0.2; gbc.gridwidth = 1;
            JLabel lbl = new JLabel(labels[i]);
            lbl.setFont(labelFont);
            lbl.setForeground(labelColor);
            cardPanel.add(lbl, gbc);

            gbc.gridx = 1; gbc.weightx = 0.8; gbc.gridwidth = 1;
            JLabel val = new JLabel(values[i]);
            val.setFont(valueFont);
            val.setForeground(valueColor);
            cardPanel.add(val, gbc);
            
            rowIndex++;
        }

        // Tạo nút Đổi mật khẩu màu cam
        JButton btnChangePassword = new JButton("Đổi mật khẩu");
        btnChangePassword.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnChangePassword.setBackground(new Color(230, 126, 34)); // Tông màu cam hệ thống
        btnChangePassword.setForeground(Color.WHITE);
        btnChangePassword.setFocusPainted(false);
        btnChangePassword.setBorderPainted(false);
        btnChangePassword.setOpaque(true);
        btnChangePassword.setContentAreaFilled(true);
        btnChangePassword.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnChangePassword.setPreferredSize(new Dimension(135, 35));
        
        JPanel pnlButtonWrapper = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        pnlButtonWrapper.setOpaque(false);
        pnlButtonWrapper.add(btnChangePassword);

        gbc.gridy = rowIndex;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(20, 15, 0, 15); 
        cardPanel.add(pnlButtonWrapper, gbc);

        btnChangePassword.addActionListener(e -> {
            if (currentUser == null) {
                JOptionPane.showMessageDialog(this, "Bạn cần đăng nhập để sử dụng chức năng này!", "Thông báo", JOptionPane.WARNING_MESSAGE);
                return;
            }
            showChangePasswordDialog(username);
        });

        JPanel wrapperPanel = new JPanel(new BorderLayout());
        wrapperPanel.setOpaque(false);
        wrapperPanel.add(cardPanel, BorderLayout.NORTH);

        add(wrapperPanel, BorderLayout.CENTER);
    }

    /**
     * Giao diện JDialog đổi mật khẩu - Đã tách layout cố định hiển thị đầy đủ 2 nút bấm
     */
    private void showChangePasswordDialog(String username) {
        Window ancestor = SwingUtilities.getWindowAncestor(this);
        JDialog dialog = new JDialog((Frame) ancestor, "Đổi Mật Khẩu", true); 
        dialog.setSize(420, 380); // Cố định kích thước hộp thoại vừa vặn khung hình
        dialog.setLocationRelativeTo(ancestor);
        dialog.setResizable(false);

        // Panel nền tổng thể sử dụng BorderLayout để phân vùng rõ rệt phần nhập và phần nút
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(new EmptyBorder(20, 30, 20, 30));

        // --- KHU VỰC 1: CÁC Ô NHẬP DỮ LIỆU ---
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 0, 6, 0);
        gbc.gridwidth = 1; 
        gbc.weightx = 1.0;

        Font labelFont = new Font("Segoe UI", Font.BOLD, 13);
        Font inputFont = new Font("Segoe UI", Font.PLAIN, 14);

        // 1. Mật khẩu hiện tại
        gbc.gridy = 0; gbc.gridx = 0;
        JLabel lblOld = new JLabel("Mật khẩu hiện tại:");
        lblOld.setFont(labelFont);
        inputPanel.add(lblOld, gbc);

        gbc.gridy = 1;
        JPasswordField txtCurrentPass = new JPasswordField();
        txtCurrentPass.setFont(inputFont);
        txtCurrentPass.setPreferredSize(new Dimension(340, 35));
        inputPanel.add(txtCurrentPass, gbc);

        // 2. Mật khẩu mới
        gbc.gridy = 2;
        JLabel lblNew = new JLabel("Mật khẩu mới:");
        lblNew.setFont(labelFont);
        inputPanel.add(lblNew, gbc);

        gbc.gridy = 3;
        JPasswordField txtNewPass = new JPasswordField();
        txtNewPass.setFont(inputFont);
        txtNewPass.setPreferredSize(new Dimension(340, 35));
        inputPanel.add(txtNewPass, gbc);

        // 3. Xác nhận mật khẩu mới
        gbc.gridy = 4;
        JLabel lblConfirm = new JLabel("Xác nhận lại mật khẩu mới:");
        lblConfirm.setFont(labelFont);
        inputPanel.add(lblConfirm, gbc);

        gbc.gridy = 5;
        JPasswordField txtConfirmPass = new JPasswordField();
        txtConfirmPass.setFont(inputFont);
        txtConfirmPass.setPreferredSize(new Dimension(340, 35));
        inputPanel.add(txtConfirmPass, gbc);

        // --- KHU VỰC 2: THANH CHỨA 2 NÚT CHỨC NĂNG (Hủy bỏ & Xác nhận) ---
        JPanel pnlAction = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        pnlAction.setOpaque(false);
        pnlAction.setBorder(new EmptyBorder(15, 0, 0, 0)); // Tạo khoảng cách nhỏ với phần nhập dữ liệu phía trên

        JButton btnCancel = new JButton("Hủy bỏ");
        btnCancel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnCancel.setPreferredSize(new Dimension(95, 35));
        btnCancel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCancel.addActionListener(e -> dialog.dispose());

        // Định dạng nút Xác nhận màu cam rực rỡ
        JButton btnConfirm = new JButton("Xác nhận");
        btnConfirm.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnConfirm.setBackground(new Color(230, 126, 34)); // Đồng bộ màu cam hệ thống
        btnConfirm.setForeground(Color.WHITE);
        btnConfirm.setFocusPainted(false);
        btnConfirm.setBorderPainted(false);
        btnConfirm.setOpaque(true);
        btnConfirm.setContentAreaFilled(true);
        btnConfirm.setPreferredSize(new Dimension(105, 35));
        btnConfirm.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnConfirm.addActionListener(e -> {
            String currentPass = new String(txtCurrentPass.getPassword()).trim();
            String newPass = new String(txtNewPass.getPassword()).trim();
            String confirmPass = new String(txtConfirmPass.getPassword()).trim();

            if (currentPass.isEmpty() || newPass.isEmpty() || confirmPass.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Vui lòng nhập đầy đủ tất cả thông tin yêu cầu!", "Thông báo", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (!newPass.equals(confirmPass)) {
                JOptionPane.showMessageDialog(dialog, "Mật khẩu xác nhận lại không trùng khớp với mật khẩu mới!", "Lỗi xác nhận", JOptionPane.ERROR_MESSAGE);
                return;
            }

            AuthController authController = new AuthController(new UserServiceImpl());
            boolean isSuccess = authController.handleChangePassword(dialog, username, currentPass, newPass);

            if (isSuccess) {
                dialog.dispose();
            }
        });

        // Thêm 2 nút bấm theo đúng thứ tự hiển thị
        pnlAction.add(btnCancel);
        pnlAction.add(btnConfirm);

        // Ghép các phân vùng lại vào Panel tổng của JDialog
        contentPanel.add(inputPanel, BorderLayout.CENTER);
        contentPanel.add(pnlAction, BorderLayout.SOUTH);

        dialog.add(contentPanel);
        dialog.setVisible(true);
    }
}