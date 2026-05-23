package resources.view;

import main.controllers.AuthController;
import main.model.User.Role;
import main.model.User.User; // Cần import model User
import main.services.impl.UserServiceImpl;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class RegisterView extends JFrame {
    private JTextField txtUsername, txtFullName, txtEmail, txtSchoolCode;
    private JPasswordField txtPassword;
    private JComboBox<Role> cbxRole;
    private JButton btnRegister, btnBackToLogin;
    private AuthController authController;

    public RegisterView() {
        authController = new AuthController(new UserServiceImpl());
        initComponent();
    }

    private void initComponent() {
        setTitle("Đông Ấm Vùng Cao - Đăng Ký");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(480, 700); 
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel bgPanel = new JPanel(new BorderLayout());
        bgPanel.setBackground(new Color(240, 242, 245));

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(new EmptyBorder(30, 45, 30, 45));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 0, 5, 0);

        JLabel lblTitle = new JLabel("TẠO TÀI KHOẢN", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setForeground(new Color(230, 126, 34)); 
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 0, 25, 0);
        mainPanel.add(lblTitle, gbc);

        gbc.gridwidth = 1;

        addLabel(mainPanel, "Tên đăng nhập:", gbc, 1);
        txtUsername = createStyledTextField();
        gbc.gridy = 2;
        mainPanel.add(txtUsername, gbc);

        addLabel(mainPanel, "Họ và tên:", gbc, 3);
        txtFullName = createStyledTextField();
        gbc.gridy = 4;
        mainPanel.add(txtFullName, gbc);

        addLabel(mainPanel, "Email:", gbc, 5);
        txtEmail = createStyledTextField();
        gbc.gridy = 6;
        mainPanel.add(txtEmail, gbc);

        addLabel(mainPanel, "Mã số (SV/GV):", gbc, 7);
        txtSchoolCode = createStyledTextField();
        gbc.gridy = 8;
        mainPanel.add(txtSchoolCode, gbc);

        addLabel(mainPanel, "Mật khẩu:", gbc, 9);
        txtPassword = new JPasswordField();
        styleComponent(txtPassword);
        gbc.gridy = 10;
        mainPanel.add(txtPassword, gbc);

        // --- VỊ TRÍ CẦN SỬA 1: PHÂN QUYỀN TRONG COMBOBOX ---
        addLabel(mainPanel, "Vai trò người dùng:", gbc, 11);
        cbxRole = new JComboBox<>();
        // Không dùng Role.values() vì sẽ bao gồm cả ADMIN
        cbxRole.addItem(Role.STUDENT);
        cbxRole.addItem(Role.LECTURER);
        
        styleComponent(cbxRole);
        cbxRole.setBackground(Color.WHITE);
        gbc.gridy = 12;
        gbc.insets = new Insets(5, 0, 30, 0); 
        mainPanel.add(cbxRole, gbc);

        btnRegister = new JButton("ĐĂNG KÝ") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (getModel().isPressed()) {
                    g2.setColor(new Color(211, 84, 0));
                } else if (getModel().isRollover()) {
                    g2.setColor(new Color(243, 156, 18));
                } else {
                    g2.setColor(new Color(230, 126, 34));
                }
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 15, 15));

                g2.setColor(Color.WHITE);
                g2.setFont(getFont());
                FontMetrics metrics = g2.getFontMetrics(getFont());
                int x = (getWidth() - metrics.stringWidth(getText())) / 2;
                int y = ((getHeight() - metrics.getHeight()) / 2) + metrics.getAscent();
                g2.drawString(getText(), x, y);
                g2.dispose();
            }
        };
        
        btnRegister.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnRegister.setContentAreaFilled(false);
        btnRegister.setBorderPainted(false);
        btnRegister.setFocusPainted(false);
        btnRegister.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnRegister.setPreferredSize(new Dimension(200, 45));
        
        gbc.gridy = 13;
        gbc.insets = new Insets(0, 40, 10, 40); 
        mainPanel.add(btnRegister, gbc);

        btnBackToLogin = new JButton("Đã có tài khoản? Đăng nhập ngay");
        btnBackToLogin.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnBackToLogin.setContentAreaFilled(false);
        btnBackToLogin.setBorderPainted(false);
        btnBackToLogin.setForeground(new Color(41, 128, 185));
        btnBackToLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        gbc.gridy = 14;
        gbc.insets = new Insets(5, 0, 0, 0);
        mainPanel.add(btnBackToLogin, gbc);

        bgPanel.add(mainPanel, BorderLayout.CENTER);
        add(bgPanel);

        // --- VỊ TRÍ CẦN SỬA 2: XỬ LÝ ĐĂNG KÝ ---
        btnRegister.addActionListener(e -> handleRegister());

        btnBackToLogin.addActionListener(e -> {
            new LoginView().setVisible(true);
            this.dispose();
        });
    }

    // --- BỔ SUNG HÀM XỬ LÝ ĐĂNG KÝ ---
    private void handleRegister() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        String fullName = txtFullName.getText().trim();
        String email = txtEmail.getText().trim();
        String schoolCode = txtSchoolCode.getText().trim();
        Role role = (Role) cbxRole.getSelectedItem();

        if (username.isEmpty() || password.isEmpty() || fullName.isEmpty() || email.isEmpty() || schoolCode.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!");
            return;
        }

        User newUser = new User();
        newUser.setUsername(username);
        newUser.setPassword(password);
        newUser.setFullName(fullName);
        newUser.setEmail(email);
        newUser.setSchoolCode(schoolCode);
        newUser.setRole(role);

        // Gọi controller để thực hiện đăng ký
        authController.register(newUser);
    }

    private void addLabel(JPanel panel, String text, GridBagConstraints gbc, int row) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(new Color(70, 70, 70));
        gbc.gridy = row;
        gbc.insets = new Insets(8, 0, 2, 0);
        panel.add(lbl, gbc);
    }

    private JTextField createStyledTextField() {
        JTextField field = new JTextField();
        styleComponent(field);
        return field;
    }

    private void styleComponent(JComponent comp) {
        comp.setPreferredSize(new Dimension(0, 38));
        comp.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        if (comp instanceof JTextField) {
            comp.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(0, 10, 0, 10)
            ));
        }
    }
}