package resources.view;

import main.controllers.AuthController;
import main.controllers.CampaignController;
import main.controllers.DisbursementController;
import main.model.Campaign.Campaign;
import main.model.Disbursement.Disbursement;
import main.model.User.Role;
import main.services.impl.CampaignServiceImpl;
import main.services.impl.DisbursementServiceImpl;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DisbursementView extends JPanel {
    private JComboBox<String> cbxCampaigns;
    private JTextField txtStage, txtAmount, txtDate, txtEvidence;
    private JTable tableDisbursements;
    private DefaultTableModel tableModel;
    
    private final DisbursementController controller;
    private final CampaignController campaignController;
    private List<Campaign> listCampaigns;

    public DisbursementView() {
        this.controller = new DisbursementController(new DisbursementServiceImpl());
        this.campaignController = new CampaignController(new CampaignServiceImpl());
        
        setLayout(new BorderLayout(15, 15));
        setBorder(new EmptyBorder(20, 20, 20, 20));
        setBackground(new Color(248, 249, 250));

        // 1. Khởi tạo bảng danh sách hiển thị dữ liệu (Tất cả các quyền đều dùng chung)
        initTable();
        
        // 2. THỰC HIỆN PHÂN QUYỀN HIỂN THỊ FORM TRÊN GIAO DIỆN
        // CHỈ duy nhất quyền ADMIN mới được hiện Form tạo đợt giải ngân
        if (AuthController.currentUser != null && AuthController.currentUser.getRole() == Role.ADMIN) {
            initForm(); // Tạo form và tự động add vào BorderLayout.NORTH
        } else {
            // LECTURER và STUDENT: Chỉ hiển thị thanh tiêu đề thông báo xem danh sách công khai
            initViewerHeader();
        }
        
        // 3. Tải dữ liệu vào bảng/combobox
        refreshData();
    }

    /**
     * Giao diện thanh tiêu đề thay thế dành cho Giảng viên & Sinh viên
     */
    private void initViewerHeader() {
        JPanel pnlHeader = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlHeader.setBackground(Color.WHITE);
        pnlHeader.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
                new EmptyBorder(15, 20, 15, 20)
        ));

        JLabel lblTitle = new JLabel("DANH SÁCH CÁC ĐỢT GIẢI NGÂN QUYÊN GÓP CÔNG KHAI");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitle.setForeground(new Color(220, 53, 69)); // Giữ tông đỏ chủ đạo giải ngân
        
        pnlHeader.add(lblTitle);
        add(pnlHeader, BorderLayout.NORTH);
    }

    private void initForm() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Color.WHITE);
        
        TitledBorder titledBorder = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230), 1), " TẠO ĐỢT GIẢI NGÂN MỚI ");
        titledBorder.setTitleFont(new Font("Segoe UI", Font.BOLD, 14));
        titledBorder.setTitleColor(new Color(220, 53, 69)); 
        
        p.setBorder(BorderFactory.createCompoundBorder(titledBorder, new EmptyBorder(15, 15, 15, 15)));
        
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 8, 8, 8);
        g.fill = GridBagConstraints.HORIZONTAL;
        Font labelFont = new Font("Segoe UI", Font.BOLD, 13);

        // Hàng 1
        g.gridx = 0; g.gridy = 0; 
        JLabel lblCamp = new JLabel("Chiến dịch:"); lblCamp.setFont(labelFont);
        p.add(lblCamp, g);
        
        g.gridx = 1; g.weightx = 1.0;
        cbxCampaigns = new JComboBox<>();
        cbxCampaigns.setPreferredSize(new Dimension(0, 35));
        p.add(cbxCampaigns, g);

        g.gridx = 2; g.weightx = 0;
        JLabel lblAmount = new JLabel("Số tiền chi:"); lblAmount.setFont(labelFont);
        p.add(lblAmount, g);
        
        g.gridx = 3; g.weightx = 1.0;
        txtAmount = new JTextField();
        txtAmount.setPreferredSize(new Dimension(0, 35));
        p.add(txtAmount, g);

        // Hàng 2
        g.gridx = 0; g.gridy = 1; g.weightx = 0;
        JLabel lblStage = new JLabel("Tên đợt (Stage):"); lblStage.setFont(labelFont);
        p.add(lblStage, g);
        
        g.gridx = 1;
        txtStage = new JTextField();
        txtStage.setPreferredSize(new Dimension(0, 35));
        p.add(txtStage, g);

        g.gridx = 2;
        JLabel lblDate = new JLabel("Ngày chi (yyyy-MM-dd):"); lblDate.setFont(labelFont);
        p.add(lblDate, g);
        
        g.gridx = 3;
        txtDate = new JTextField();
        txtDate.setPreferredSize(new Dimension(0, 35));
        p.add(txtDate, g);

        // Hàng 3
        g.gridx = 0; g.gridy = 2;
        JLabel lblEvidence = new JLabel("Minh chứng:"); lblEvidence.setFont(labelFont);
        p.add(lblEvidence, g);
        
        g.gridx = 1; g.gridwidth = 2;
        txtEvidence = new JTextField();
        txtEvidence.setPreferredSize(new Dimension(0, 35));
        p.add(txtEvidence, g);

        g.gridx = 3; g.gridwidth = 1;
        
        JButton btnAdd = createStyledButton("LƯU GIẢI NGÂN", new Color(220, 53, 69));
        btnAdd.setPreferredSize(new Dimension(0, 35));
        p.add(btnAdd, g);

        btnAdd.addActionListener(e -> {
            int idx = cbxCampaigns.getSelectedIndex();
            if(idx == -1) return;
            boolean ok = controller.createDisbursement(this, listCampaigns.get(idx).getId(), 
                    txtStage.getText(), txtAmount.getText(), txtDate.getText(), txtEvidence.getText());
            if(ok) {
                txtStage.setText("");
                txtAmount.setText("");
                txtEvidence.setText("");
                refreshData();
            }
        });

        add(p, BorderLayout.NORTH);
    }

    private void initTable() {
        String[] columns = {"ID", "Chiến dịch ID", "Tên đợt", "Số tiền chi", "Ngày chi", "Minh chứng"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        
        tableDisbursements = new JTable(tableModel);
        tableDisbursements.setRowHeight(30);
        tableDisbursements.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tableDisbursements.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tableDisbursements.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tableDisbursements.setGridColor(new Color(235, 235, 235));

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        tableDisbursements.getColumnModel().getColumn(0).setPreferredWidth(50);
        tableDisbursements.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        tableDisbursements.getColumnModel().getColumn(4).setCellRenderer(centerRenderer);

        JScrollPane scrollPane = new JScrollPane(tableDisbursements);
        scrollPane.getViewport().setBackground(Color.WHITE);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(230, 230, 230)));
        
        add(scrollPane, BorderLayout.CENTER);
    }
    
    private JButton createStyledButton(String text, Color color) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color baseColor = getModel().isPressed() ? color.darker() : (getModel().isRollover() ? color.brighter() : color);
                g2.setColor(baseColor);
                g2.fill(new java.awt.geom.RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 10, 10));
                g2.setColor(Color.WHITE);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = ((getHeight() - fm.getHeight()) / 2) + fm.getAscent();
                g2.drawString(getText(), x, y);
                g2.dispose();
            }
        };
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setPreferredSize(new Dimension(160, 35));
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void refreshData() {
        // Chỉ nạp dữ liệu ComboBox nếu là ADMIN (Vì các Role khác không có phần nhập liệu để tránh NullPointerException)
        if (AuthController.currentUser != null && AuthController.currentUser.getRole() == Role.ADMIN) {
            if (cbxCampaigns != null) {
                cbxCampaigns.removeAllItems();
                listCampaigns = campaignController.loadAllCampaigns(this);
                if(listCampaigns != null) {
                    for(Campaign c : listCampaigns) {
                        cbxCampaigns.addItem(c.getTitle() + " (Quỹ hiện tại: " + String.format("%,.0f", c.getCurrentAmount()) + " VNĐ)");
                    }
                }
            }
        }

        // Tải dữ liệu Table hiển thị công khai cho mọi phân quyền
        tableModel.setRowCount(0);
        List<Disbursement> list = controller.loadDisbursements(this);
        if(list != null) {
            for(Disbursement d : list) {
                tableModel.addRow(new Object[]{
                    d.getId(), 
                    d.getCampaignId(), 
                    d.getStageName(), 
                    String.format("%,.0f", d.getAmount()), 
                    d.getDisbursementDate(), 
                    d.getEvidencePath()
                });
            }
        }
    }
}