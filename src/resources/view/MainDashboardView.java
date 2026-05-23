package resources.view;

import main.model.User.User;
import main.model.User.Role;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import main.controllers.AuthController;

public class MainDashboardView extends JFrame {
    private JPanel sidebar;
    private JPanel contentArea;
    private CardLayout cardLayout;
    private User currentUser;

    // Các panel chức năng
    private HomeView homeView;
    private CampaignView campaignView;
    private DonationView donationView;
    private DisbursementView disbursementView;
    private PostView postView;
    private AccountView accountView; 

    public MainDashboardView() {
        this.currentUser = AuthController.currentUser;
        
        if (this.currentUser == null) {
            JOptionPane.showMessageDialog(null, "Phiên đăng nhập đã hết hạn. Vui lòng đăng nhập lại.");
            new LoginView().setVisible(true);
            this.dispose();
            return;
        }
        
        initComponent();
    }

    private void initComponent() {
        setTitle("Hệ thống Quản lý Quyên góp - Đông Ấm Vùng Cao");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        // --- 1. SIDEBAR ---
        sidebar = new JPanel();
        sidebar.setBackground(new Color(44, 62, 80));
        sidebar.setPreferredSize(new Dimension(260, 0));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        JPanel sideHeader = new JPanel(new BorderLayout());
        sideHeader.setPreferredSize(new Dimension(260, 90));
        sideHeader.setMaximumSize(new Dimension(260, 90));
        sideHeader.setBackground(new Color(230, 126, 34));
        
        JLabel lblBrand = new JLabel("ĐÔNG ẤM VÙNG CAO", SwingConstants.CENTER);
        lblBrand.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblBrand.setForeground(Color.WHITE);
        sideHeader.add(lblBrand, BorderLayout.CENTER);
        sidebar.add(sideHeader);

        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));

        // --- MENU SIDEBAR ---
        addMenuButton("Trang Chủ", "HOME");
        addMenuButton("Chiến dịch", "CAMPAIGN");
        addMenuButton("Quyên góp", "DONATION");
        addMenuButton("Bài Viết", "POST");
        
        // --- CẬP NHẬT PHÂN QUYỀN HIỂN THỊ NÚT SIDEBAR ---
        // Cho phép ADMIN, LECTURER và STUDENT đều nhìn thấy nút "Giải ngân"
        Role currentRole = currentUser.getRole();
        if (currentRole == Role.ADMIN || currentRole == Role.LECTURER || currentRole == Role.STUDENT) {
            addMenuButton("Giải ngân", "DISBURSE");
        }

        sidebar.add(Box.createVerticalGlue());

        addMenuButton("Tài khoản", "ACCOUNT"); 
        sidebar.add(Box.createRigidArea(new Dimension(0, 10))); 
        addMenuButton("Đăng Xuất", "LOGOUT");
        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));

        // --- 2. CONTENT AREA ---
        cardLayout = new CardLayout();
        contentArea = new JPanel(cardLayout);
        contentArea.setBackground(new Color(245, 246, 250));

        homeView = new HomeView();
        campaignView = new CampaignView();
        donationView = new DonationView();
        postView = new PostView();
        accountView = new AccountView(); 

        contentArea.add(homeView, "HOME");
        contentArea.add(campaignView, "CAMPAIGN");
        contentArea.add(donationView, "DONATION");
        contentArea.add(postView, "POST");
        contentArea.add(accountView, "ACCOUNT"); 

        // --- CẬP NHẬT PHÂN QUYỀN KHỞI TẠO PANEL NỘI DUNG ---
        // Cho phép nạp DisbursementView vào bộ điều hướng CardLayout cho cả ADMIN, LECTURER và STUDENT
        if (currentRole == Role.ADMIN || currentRole == Role.LECTURER || currentRole == Role.STUDENT) {
            disbursementView = new DisbursementView();
            contentArea.add(disbursementView, "DISBURSE");
        }

        // --- 3. TOP BAR ---
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(Color.WHITE);
        topBar.setPreferredSize(new Dimension(0, 65));
        topBar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 225, 230)),
                new EmptyBorder(0, 20, 0, 30)
        ));

        JLabel lblTopTitle = new JLabel("Bảng Điều Khiển");
        lblTopTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTopTitle.setForeground(new Color(50, 50, 50));
        topBar.add(lblTopTitle, BorderLayout.WEST);

        JLabel lblUser = new JLabel("Xin chào, " + currentUser.getFullName() + " [" + currentUser.getRole().getDisplayName() + "]");
        lblUser.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblUser.setForeground(new Color(100, 100, 100));
        topBar.add(lblUser, BorderLayout.EAST);

        add(sidebar, BorderLayout.WEST);
        add(topBar, BorderLayout.NORTH);
        add(contentArea, BorderLayout.CENTER);

        sidebar.revalidate();
        sidebar.repaint();
    }

    private void addMenuButton(String text, String cardName) {
        JPanel btn = new JPanel(new BorderLayout());
        btn.setPreferredSize(new Dimension(260, 55));
        btn.setMaximumSize(new Dimension(260, 55));
        btn.setBackground(new Color(44, 62, 80));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createMatteBorder(0, 5, 0, 0, new Color(44, 62, 80)));

        JLabel lbl = new JLabel(text);
        lbl.setBorder(new EmptyBorder(0, 25, 0, 0));
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lbl.setForeground(new Color(189, 195, 199));
        btn.add(lbl, BorderLayout.CENTER);

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(new Color(52, 73, 94));
                btn.setBorder(BorderFactory.createMatteBorder(0, 5, 0, 0, new Color(230, 126, 34)));
                lbl.setForeground(Color.WHITE);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(new Color(44, 62, 80));
                btn.setBorder(BorderFactory.createMatteBorder(0, 5, 0, 0, new Color(44, 62, 80)));
                lbl.setForeground(new Color(189, 195, 199));
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                if (cardName.equals("LOGOUT")) {
                    int confirm = JOptionPane.showConfirmDialog(null, "Bạn có chắc chắn muốn đăng xuất?", "Xác nhận", JOptionPane.YES_NO_OPTION);
                    if (confirm == JOptionPane.YES_OPTION) {
                        dispose();
                        new LoginView().setVisible(true);
                    }
                } else {
                    cardLayout.show(contentArea, cardName);
                }
            }
        });

        sidebar.add(btn);
    }
}