package resources.view;

import main.controllers.AuthController;
import main.services.impl.UserServiceImpl;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

public class LoginView extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnSwitchToRegister;

    private final AuthController authController;

    public LoginView() {
        // Khởi tạo Controller (Tiêm Service vào)
        this.authController = new AuthController(new UserServiceImpl());
        initComponent();
        addEvents();
    }

    private void initComponent() {
        setTitle("Đông Ấm Vùng Cao - Đăng Nhập");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 650); // Chiều cao 650 đảm bảo vừa vặn không gian cho logo
        setLocationRelativeTo(null);
        setResizable(false);

        // Panel nền ngoài cùng (Màu xám nhạt để tạo hiệu ứng nổi cho form)
        JPanel bgPanel = new JPanel(new GridBagLayout());
        bgPanel.setBackground(new Color(240, 242, 245));

        // Panel chứa nội dung chính (Thiết kế dạng Card màu trắng, bo góc)
        JPanel mainPanel = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE); // Nền Card màu trắng
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 20, 20));
                g2.dispose();
            }
        };
        mainPanel.setOpaque(false);
        mainPanel.setBorder(new EmptyBorder(30, 40, 30, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 0, 6, 0);

        // --- HÀNG 0: CHÈN LOGO ĐẠI HỌC CÔNG NGHIỆP HÀ NỘI ---
        GridBagConstraints gbcLogo = new GridBagConstraints();
        gbcLogo.gridx = 0;
        gbcLogo.gridy = 0;
        gbcLogo.fill = GridBagConstraints.NONE; // Giữ nguyên khối hình, không kéo dãn
        gbcLogo.anchor = GridBagConstraints.CENTER; // Căn giữa
        gbcLogo.insets = new Insets(0, 0, 15, 0); 
        
        try {
            // CÁCH CHUẨN NHẤT: Đọc tài nguyên từ gốc của Source Packages (Thêm dấu / ở đầu)
            java.net.URL imgURL = LoginView.class.getResource("/resources/view/haui_logo.png");
            
            // Cách dự phòng nếu chạy trực tiếp file đơn lẻ trong một số môi trường IDE đặc biệt
            if (imgURL == null) {
                java.io.File file = new java.io.File("src/resources/view/haui_logo.png");
                if (file.exists()) {
                    imgURL = file.toURI().toURL();
                }
            }

            if (imgURL != null) {
                ImageIcon rawIcon = new ImageIcon(imgURL);
                Image img = rawIcon.getImage();
                
                // Khắc phục hoàn toàn tình trạng ảnh trống bằng cách ép nạp thông qua ImageIcon
                Image scaledImage = img.getScaledInstance(90, 90, Image.SCALE_SMOOTH);
                JLabel lblLogo = new JLabel(new ImageIcon(scaledImage));
                
                // Đảm bảo kích thước hiển thị tối thiểu cho Label để layout GridBagLayout không bóp nghẹt diện tích
                lblLogo.setPreferredSize(new Dimension(90, 90));
                lblLogo.setMinimumSize(new Dimension(90, 90));
                lblLogo.setHorizontalAlignment(SwingConstants.CENTER);
                
                mainPanel.add(lblLogo, gbcLogo);
                System.out.println("Tải logo thành công từ: " + imgURL.getPath());
            } else {
                System.out.println("LỖI: Không tìm thấy tệp haui_logo.png trong gói resources.view!");
            }
        } catch (Exception e) {
            System.out.println("Lỗi đồ họa hiển thị logo: " + e.getMessage());
            e.printStackTrace();
        }

        // --- HÀNG 1: LABEL TITLE ---
        JLabel lblTitle = new JLabel("ĐÔNG ẤM VÙNG CAO", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 26)); 
        lblTitle.setForeground(new Color(230, 126, 34)); 
        gbc.gridy = 1;
        gbc.insets = new Insets(5, 0, 5, 0);
        mainPanel.add(lblTitle, gbc);

        // --- HÀNG 2: LABEL SUBTITLE ---
        JLabel lblSubTitle = new JLabel("Hệ thống quản lý quyên góp", SwingConstants.CENTER);
        lblSubTitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubTitle.setForeground(new Color(120, 120, 120));
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 20, 0); 
        mainPanel.add(lblSubTitle, gbc);

        // --- HÀNG 3: LABEL USERNAME ---
        gbc.insets = new Insets(10, 0, 5, 0);
        JLabel lblUser = new JLabel("Tên đăng nhập:");
        lblUser.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblUser.setForeground(new Color(70, 70, 70));
        gbc.gridy = 3;
        mainPanel.add(lblUser, gbc);

        // --- HÀNG 4: TEXTFIELD USERNAME ---
        txtUsername = new JTextField();
        txtUsername.setPreferredSize(new Dimension(300, 42));
        txtUsername.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtUsername.putClientProperty("JTextField.placeholderText", "Nhập tài khoản...");
        txtUsername.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        gbc.gridy = 4;
        mainPanel.add(txtUsername, gbc);

        // --- HÀNG 5: LABEL PASSWORD ---
        JLabel lblPass = new JLabel("Mật khẩu:");
        lblPass.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblPass.setForeground(new Color(70, 70, 70));
        gbc.gridy = 5;
        mainPanel.add(lblPass, gbc);

        // --- HÀNG 6: TEXTFIELD PASSWORD ---
        txtPassword = new JPasswordField();
        txtPassword.setPreferredSize(new Dimension(300, 42));
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtPassword.putClientProperty("JTextField.placeholderText", "••••••••");
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        gbc.gridy = 6;
        gbc.insets = new Insets(10, 0, 25, 0); 
        mainPanel.add(txtPassword, gbc);

        // --- HÀNG 7: BUTTON LOGIN ---
        btnLogin = new JButton("ĐĂNG NHẬP") {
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
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 12, 12));

                g2.setColor(Color.WHITE);
                g2.setFont(getFont());
                FontMetrics metrics = g2.getFontMetrics(getFont());
                int x = (getWidth() - metrics.stringWidth(getText())) / 2;
                int y = ((getHeight() - metrics.getHeight()) / 2) + metrics.getAscent();
                g2.drawString(getText(), x, y);
                g2.dispose();
            }
        };

        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnLogin.setContentAreaFilled(false);
        btnLogin.setBorderPainted(false);
        btnLogin.setFocusPainted(false);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogin.setPreferredSize(new Dimension(300, 45));

        gbc.gridy = 7;
        gbc.insets = new Insets(0, 0, 15, 0);
        mainPanel.add(btnLogin, gbc);

        // --- HÀNG 8: BUTTON SWITCH TO REGISTER ---
        btnSwitchToRegister = new JButton("Chưa có tài khoản? Đăng ký ngay");
        btnSwitchToRegister.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnSwitchToRegister.setContentAreaFilled(false);
        btnSwitchToRegister.setBorderPainted(false);
        btnSwitchToRegister.setFocusPainted(false);
        btnSwitchToRegister.setForeground(new Color(41, 128, 185));
        btnSwitchToRegister.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnSwitchToRegister.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btnSwitchToRegister.setForeground(new Color(52, 152, 219));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                btnSwitchToRegister.setForeground(new Color(41, 128, 185));
            }
        });

        gbc.gridy = 8;
        gbc.insets = new Insets(5, 0, 0, 0);
        mainPanel.add(btnSwitchToRegister, gbc);

        // Đưa form chính vào giữa nền xám bên ngoài
        bgPanel.add(mainPanel);
        add(bgPanel);
    }

    private void addEvents() {
        btnLogin.addActionListener(e -> {
            String username = txtUsername.getText();
            String password = new String(txtPassword.getPassword());

            boolean success = authController.handleLogin(this, username, password);

            if (success) {
                new MainDashboardView().setVisible(true);
                this.dispose();
            }
        });

        btnSwitchToRegister.addActionListener(e -> {
            new RegisterView().setVisible(true);
            this.dispose();
        });
    }
}