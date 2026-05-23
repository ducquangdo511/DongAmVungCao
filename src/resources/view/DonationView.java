package resources.view;

import main.model.Donation.DonationType;
import main.model.User.Role;
import main.model.User.User;
import main.controllers.AuthController;
import main.controllers.CampaignController;
import main.controllers.DonationController;
import main.model.Campaign.Campaign;
import main.model.Donation.Donation;
import main.services.impl.CampaignServiceImpl;
import main.services.impl.DonationServiceImpl;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.List;

public class DonationView extends JPanel {

    private JComboBox<String> cbxCampaigns;
    private JTextField txtAmount, txtMessage;
    private JComboBox<DonationType> cbxType;
    private JButton btnDonate, btnApprove, btnReject, btnRefresh;
    private JTable tableDonations;
    private DefaultTableModel tableModel;
    
    // Biến instance cực kỳ quan trọng để điều khiển ẩn hiện
    private JPanel formPanel; 

    private final DonationController donationController;
    private final CampaignController campaignController;
    private List<Campaign> listCampaigns;

    public DonationView() {
        this.donationController = new DonationController(new DonationServiceImpl());
        this.campaignController = new CampaignController(new CampaignServiceImpl());

        setLayout(new BorderLayout(15, 15));
        setBorder(new EmptyBorder(20, 20, 20, 20));
        setBackground(new Color(245, 246, 250));
        
        initFormPanel();
        initTablePanel();
        addEvents();
        
        loadCampaignData(); 
        loadDonationData(); 
        
        // Gọi hàm phân quyền cuối cùng để cập nhật giao diện ngay khi mở
        applyRolePermissions();
    }

    private void applyRolePermissions() {
        User user = AuthController.currentUser;
        if (user == null || formPanel == null) return;

        Role role = user.getRole();
        
        // --- LOGIC PHÂN QUYỀN CHUẨN ---
        // 1. Chỉ hiện Form quyên góp nếu là Sinh viên (STUDENT) hoặc Giảng viên (LECTURER)
        boolean isContributor = (role == Role.STUDENT || role == Role.LECTURER);
        formPanel.setVisible(isContributor); 

        // 2. Chỉ ADMIN mới thấy các nút Duyệt và Từ chối
        boolean isAdmin = (role == Role.ADMIN);
        btnApprove.setVisible(isAdmin);
        btnReject.setVisible(isAdmin);

        // Bắt buộc gọi 2 lệnh này để Swing vẽ lại màn hình ngay lập tức
        this.revalidate();
        this.repaint();
    }

    private void initFormPanel() {
        // KHÔNG ĐƯỢC ghi "JPanel formPanel =" vì sẽ làm mất tác dụng của biến ở trên
        formPanel = new JPanel(new GridBagLayout()); 
        formPanel.setBackground(Color.WHITE);
        
        TitledBorder titledBorder = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1), " GỬI LƯỢT ỦNG HỘ ");
        titledBorder.setTitleFont(new Font("Segoe UI", Font.BOLD, 14));
        titledBorder.setTitleColor(new Color(44, 62, 80));
        formPanel.setBorder(BorderFactory.createCompoundBorder(titledBorder, new EmptyBorder(15, 15, 15, 15)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("Segoe UI", Font.BOLD, 13);

        gbc.gridx = 0; gbc.gridy = 0; 
        JLabel lblCamp = new JLabel("Chiến dịch:"); lblCamp.setFont(labelFont);
        formPanel.add(lblCamp, gbc);
        
        gbc.gridx = 1; gbc.weightx = 1.0;
        cbxCampaigns = new JComboBox<>();
        cbxCampaigns.setPreferredSize(new Dimension(0, 35));
        formPanel.add(cbxCampaigns, gbc);

        gbc.gridx = 2; gbc.weightx = 0;
        JLabel lblType = new JLabel("Loại:"); lblType.setFont(labelFont);
        formPanel.add(lblType, gbc);
        
        gbc.gridx = 3; gbc.weightx = 1.0;
        cbxType = new JComboBox<>(DonationType.values());
        cbxType.setPreferredSize(new Dimension(0, 35));
        formPanel.add(cbxType, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        JLabel lblAmount = new JLabel("Số tiền:"); lblAmount.setFont(labelFont);
        formPanel.add(lblAmount, gbc);
        
        gbc.gridx = 1;
        txtAmount = new JTextField();
        txtAmount.setPreferredSize(new Dimension(0, 35));
        formPanel.add(txtAmount, gbc);

        gbc.gridx = 2;
        JLabel lblMsg = new JLabel("Lời nhắn:"); lblMsg.setFont(labelFont);
        formPanel.add(lblMsg, gbc);
        
        gbc.gridx = 3;
        txtMessage = new JTextField();
        txtMessage.setPreferredSize(new Dimension(0, 35));
        formPanel.add(txtMessage, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 4;
        gbc.insets = new Insets(15, 10, 5, 10);
        
        // Nút Gửi màu xanh lá cây đậm nét
        btnDonate = createStyledButton("GỬI ỦNG HỘ NGAY", new Color(40, 167, 69));
        btnDonate.setPreferredSize(new Dimension(0, 42));
        formPanel.add(btnDonate, gbc);
        
        add(formPanel, BorderLayout.NORTH);
    }

    private void initTablePanel() {
        JPanel tablePanel = new JPanel(new BorderLayout(0, 10));
        tablePanel.setOpaque(false);

        String[] columnNames = {"ID", "Người ủng hộ", "Tên chiến dịch", "Số tiền", "Loại", "Ngày", "Trạng thái"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        
        tableDonations = new JTable(tableModel);
        tableDonations.setRowHeight(35);
        tableDonations.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        JScrollPane scrollPane = new JScrollPane(tableDonations);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // Vùng chứa nút bấm góc dưới bên phải
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        actionPanel.setOpaque(false);

        // PHỤC HỒI MÀU SẮC RỰC RỠ CHO CÁC NÚT
        btnRefresh = createStyledButton("Làm mới", new Color(108, 117, 125)); // Xám đậm
        btnApprove = createStyledButton("Duyệt ủng hộ", new Color(0, 123, 255)); // Xanh dương tươi
        btnReject = createStyledButton("Từ chối", new Color(220, 53, 69)); // Đỏ rực

        actionPanel.add(btnRefresh);
        actionPanel.add(btnApprove);
        actionPanel.add(btnReject);
        
        tablePanel.add(actionPanel, BorderLayout.SOUTH);
        add(tablePanel, BorderLayout.CENTER);
    }

    // HÀM TẠO NÚT BẤM VỚI ĐỘ PHÂN GIẢI MÀU SẮC CAO
    private JButton createStyledButton(String text, Color baseColor) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                // Khử răng cưa cho nút mịn hơn
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Trạng thái màu khi Hover/Press
                if (getModel().isPressed()) {
                    g2.setColor(baseColor.darker());
                } else if (getModel().isRollover()) {
                    g2.setColor(baseColor.brighter());
                } else {
                    g2.setColor(baseColor);
                }
                
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 12, 12));
                
                // Chữ màu trắng hiện rõ trên nền màu
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 13));
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = ((getHeight() - fm.getHeight()) / 2) + fm.getAscent();
                g2.drawString(getText(), x, y);
                g2.dispose();
            }
        };
        btn.setPreferredSize(new Dimension(150, 38));
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void loadDonationData() {
        tableModel.setRowCount(0);
        List<Donation> donations;
        User user = AuthController.currentUser;

        // Admin/Giảng viên xem hết, Sinh viên xem của mình
        if (user.getRole() == Role.ADMIN || user.getRole() == Role.LECTURER) {
            donations = donationController.getAllDonations(this);
        } else {
            donations = donationController.getDonationsByUser(this, user.getId());
        }

        if (donations != null) {
            for (Donation d : donations) {
                
                // --- ĐOẠN CODE SỬA: TRA CỨU TÊN CHIẾN DỊCH TỪ ID ---
                String campaignName = "Không xác định (ID: " + d.getCampaignId() + ")";
                if (listCampaigns != null) {
                    for (Campaign c : listCampaigns) {
                        if (c.getId() == d.getCampaignId()) {
                            campaignName = c.getTitle(); // Tìm thấy tên chính diện rồi!
                            break;
                        }
                    }
                }
                // --------------------------------------------------

                Object[] row = {
                    d.getId(), 
                    d.getDonorName(), 
                    campaignName, // Thay vì truyền d.getCampaignId(), ta truyền campaignName vào đây!
                    String.format("%,.0f", d.getAmount()),
                    d.getType().getDisplayName(),
                    d.getDonationDate(),
                    d.getStatus().getDisplayName()
                };
                tableModel.addRow(row);
            }
        }
    }

    private void loadCampaignData() {
        cbxCampaigns.removeAllItems();
        listCampaigns = campaignController.loadAllCampaigns(this);
        if (listCampaigns != null) {
            for (Campaign c : listCampaigns) {
                cbxCampaigns.addItem(c.getTitle());
            }
        }
    }

    private void addEvents() {
        btnDonate.addActionListener(e -> {
            int selectedIdx = cbxCampaigns.getSelectedIndex();
            if (selectedIdx == -1) return;
            int campaignId = listCampaigns.get(selectedIdx).getId();
            if (donationController.createDonation(this, AuthController.currentUser.getId(), campaignId, txtAmount.getText(), (DonationType) cbxType.getSelectedItem(), txtMessage.getText())) {
                txtAmount.setText(""); txtMessage.setText(""); loadDonationData();
            }
        });

        btnApprove.addActionListener(e -> {
            int row = tableDonations.getSelectedRow();
            if (row != -1) {
                int id = (int) tableModel.getValueAt(row, 0);
                if (donationController.approveDonation(this, id)) loadDonationData();
            }
        });

        btnReject.addActionListener(e -> {
            int row = tableDonations.getSelectedRow();
            if (row != -1) {
                int id = (int) tableModel.getValueAt(row, 0);
                if (donationController.rejectDonation(this, id)) loadDonationData();
            }
        });

        btnRefresh.addActionListener(e -> { loadCampaignData(); loadDonationData(); });
    }
}