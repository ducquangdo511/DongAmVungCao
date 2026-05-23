package resources.view;

import main.model.Campaign.CampaignStatus;
import main.controllers.AuthController;
import main.controllers.CampaignController;
import main.model.Campaign.Campaign;
import main.model.User.Role;
import main.model.User.User;
import main.services.impl.CampaignServiceImpl;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.List;

public class CampaignView extends JPanel {

    private JTextField txtTitle, txtDescription, txtTargetAmount, txtStartDate, txtEndDate, txtSearch;
    private JButton btnAdd, btnEdit, btnDelete, btnChangeStatus, btnRefresh;
    private JTable tableCampaigns;
    private DefaultTableModel tableModel;
    private TableRowSorter<DefaultTableModel> sorter;
    private final CampaignController campaignController;
    
    // Panel chứa form nhập liệu - cần để instance để ẩn/hiện theo quyền
    private JPanel formWrapper; 
    private List<Campaign> currentCampaigns;

    public CampaignView() {
        this.campaignController = new CampaignController(new CampaignServiceImpl());
        initComponent();
        loadTableData();
        
        // Gọi hàm phân quyền ngay sau khi load xong UI
        applyRolePermissions();
    }

    /**
     * Hàm xử lý phân quyền hiển thị
     */
    private void applyRolePermissions() {
        User user = AuthController.currentUser;
        if (user == null) return;

        // Kiểm tra quyền Admin (so sánh cả Enum và String để đảm bảo chính xác)
        boolean isAdmin = user.getRole() == Role.ADMIN || user.getRole().name().equals("ADMIN");

        // 1. Ẩn/Hiện khu vực nhập liệu
        if (formWrapper != null) {
            formWrapper.setVisible(isAdmin);
        }

        // 2. Ẩn/Hiện các nút chức năng quản trị
        btnAdd.setVisible(isAdmin);
        btnEdit.setVisible(isAdmin);
        btnDelete.setVisible(isAdmin);
        btnChangeStatus.setVisible(isAdmin);

        // 3. Ép Java vẽ lại giao diện để cập nhật thay đổi setVisible
        this.revalidate();
        this.repaint();
    }

    private void initComponent() {
        setBackground(new Color(245, 246, 250));
        setLayout(new BorderLayout(0, 15));
        setBorder(new EmptyBorder(25, 25, 25, 25));

        // --- 1. Top Panel (Tiêu đề và Tìm kiếm) ---
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);

        JLabel lblTitle = new JLabel("Danh Sách Chiến Dịch");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitle.setForeground(new Color(44, 62, 80));
        topPanel.add(lblTitle, BorderLayout.WEST);

        JPanel searchContainer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        searchContainer.setOpaque(false);
        
        JLabel lblSearch = new JLabel("Tìm kiếm:");
        lblSearch.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        txtSearch = new JTextField();
        txtSearch.setPreferredSize(new Dimension(250, 35));
        txtSearch.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtSearch.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            new EmptyBorder(0, 10, 0, 10)
        ));

        searchContainer.add(lblSearch);
        searchContainer.add(txtSearch);
        topPanel.add(searchContainer, BorderLayout.EAST);

        // --- 2. Form Panel (Khu vực nhập liệu của Admin) ---
        formWrapper = new JPanel(new BorderLayout());
        formWrapper.setBackground(Color.WHITE);
        formWrapper.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230)),
            new EmptyBorder(15, 15, 15, 15)
        ));

        JPanel formFields = new JPanel(new GridLayout(2, 5, 15, 5));
        formFields.setOpaque(false);

        Font labelFont = new Font("Segoe UI", Font.BOLD, 13);
        String[] labels = {"Tên chiến dịch", "Mô tả", "Mục tiêu (VNĐ)", "Ngày bắt đầu", "Ngày kết thúc"};
        for (String label : labels) {
            JLabel lbl = new JLabel(label);
            lbl.setFont(labelFont);
            formFields.add(lbl);
        }

        txtTitle = createStyledTextField();
        txtDescription = createStyledTextField();
        txtTargetAmount = createStyledTextField();
        txtStartDate = createStyledTextField();
        txtEndDate = createStyledTextField();

        formFields.add(txtTitle);
        formFields.add(txtDescription);
        formFields.add(txtTargetAmount);
        formFields.add(txtStartDate);
        formFields.add(txtEndDate);

        formWrapper.add(formFields, BorderLayout.CENTER);

        JPanel northPanel = new JPanel(new BorderLayout(0, 20));
        northPanel.setOpaque(false);
        northPanel.add(topPanel, BorderLayout.NORTH);
        northPanel.add(formWrapper, BorderLayout.CENTER);
        add(northPanel, BorderLayout.NORTH);

        // --- 3. Table Panel (Bảng hiển thị) ---
        String[] columns = {"ID", "Tên Chiến Dịch", "Mục Tiêu", "Đã Quyên Góp", "Ngày Bắt Đầu", "Ngày Kết Thúc", "Trạng Thái"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        
        tableCampaigns = new JTable(tableModel);
        sorter = new TableRowSorter<>(tableModel);
        tableCampaigns.setRowSorter(sorter);
        customizeTable();

        JScrollPane scrollPane = new JScrollPane(tableCampaigns);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(230, 230, 230)));
        scrollPane.getViewport().setBackground(Color.WHITE);
        add(scrollPane, BorderLayout.CENTER);

        // --- 4. Action Panel (Các nút bấm) ---
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        actionPanel.setOpaque(false);

        btnAdd = createStyledButton("Thêm Mới", new Color(46, 204, 113));
        btnEdit = createStyledButton("Sửa", new Color(241, 196, 15));
        btnDelete = createStyledButton("Xóa", new Color(231, 76, 60));
        btnChangeStatus = createStyledButton("Trạng thái", new Color(52, 152, 219));
        btnRefresh = createStyledButton("Làm mới", new Color(149, 165, 166));

        actionPanel.add(btnAdd);
        actionPanel.add(btnEdit);
        actionPanel.add(btnDelete);
        actionPanel.add(btnChangeStatus);
        actionPanel.add(btnRefresh);
        add(actionPanel, BorderLayout.SOUTH);

        addEvents();
    }

    private JTextField createStyledTextField() {
        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(0, 35));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(210, 210, 210)),
            new EmptyBorder(5, 8, 5, 8)
        ));
        return field;
    }

    private void customizeTable() {
        tableCampaigns.setRowHeight(45);
        tableCampaigns.setIntercellSpacing(new Dimension(0, 0));
        tableCampaigns.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tableCampaigns.setSelectionBackground(new Color(52, 152, 219, 30));
        tableCampaigns.setSelectionForeground(Color.BLACK);
        tableCampaigns.setShowVerticalLines(false);
        tableCampaigns.setGridColor(new Color(240, 240, 240));

        JTableHeader header = tableCampaigns.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(248, 249, 250));
        header.setForeground(new Color(72, 84, 96));
        header.setPreferredSize(new Dimension(0, 45));
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 220, 220)));

        // Renderer để đổi màu sắc theo trạng thái
        tableCampaigns.getColumnModel().getColumn(6).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                lbl.setHorizontalAlignment(SwingConstants.CENTER);
                lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
                if (value != null) {
                    String status = value.toString();
                    if (status.contains("Đang gây quỹ")) lbl.setForeground(new Color(39, 174, 96));
                    else if (status.contains("Hoàn thành")) lbl.setForeground(new Color(41, 128, 185));
                    else if (status.contains("Đang giải ngân")) lbl.setForeground(new Color(211, 84, 0));
                    else lbl.setForeground(new Color(127, 140, 141));
                }
                return lbl;
            }
        });
    }

    private JButton createStyledButton(String text, Color color) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color baseColor = getModel().isPressed() ? color.darker() : (getModel().isRollover() ? color.brighter() : color);
                g2.setColor(baseColor);
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 10, 10));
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
        btn.setPreferredSize(new Dimension(130, 40));
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void loadTableData() {
        tableModel.setRowCount(0);
    // Lưu lại danh sách được load lên
        currentCampaigns = campaignController.loadAllCampaigns(this); 
    
        if (currentCampaigns != null) {
        for (Campaign c : currentCampaigns) {
            Object[] row = {
                c.getId(), c.getTitle(),
                String.format("%,.0f", c.getTargetAmount()),
                String.format("%,.0f", c.getCurrentAmount()),
                c.getStartDate().toString(), c.getEndDate().toString(),
                c.getStatus().getDisplayName()
            };
            tableModel.addRow(row);
        }
    }
}

    private void clearForm() {
        txtTitle.setText("");
        txtDescription.setText("");
        txtTargetAmount.setText("");
        txtStartDate.setText("");
        txtEndDate.setText("");
    }

    private void addEvents() {
        // Tìm kiếm nhanh
        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {
                String text = txtSearch.getText();
                if (text.trim().isEmpty()) sorter.setRowFilter(null);
                else sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
            }
            
        });

        // Thêm chiến dịch
        btnAdd.addActionListener(e -> {
            int currentUserId = (AuthController.currentUser != null) ? AuthController.currentUser.getId() : 1; 
            if (txtTitle.getText().trim().isEmpty() || txtDescription.getText().trim().isEmpty() ||
                txtTargetAmount.getText().trim().isEmpty() || txtStartDate.getText().trim().isEmpty() ||
                txtEndDate.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin.");
                return;
            }
            boolean success = campaignController.createCampaign(this, txtTitle.getText(), txtDescription.getText(), 
                txtTargetAmount.getText(), txtStartDate.getText(), txtEndDate.getText(), currentUserId);
            if (success) { clearForm(); loadTableData(); }
        });

        // Xóa chiến dịch
        btnDelete.addActionListener(e -> {
            int row = tableCampaigns.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn chiến dịch!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int modelRow = tableCampaigns.convertRowIndexToModel(row);
            int id = (int) tableModel.getValueAt(modelRow, 0);
            
            int confirm = JOptionPane.showConfirmDialog(this, "Xác nhận xóa chiến dịch này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (campaignController.deleteCampaign(this, id)) loadTableData();
            }
        });
        
        tableCampaigns.getSelectionModel().addListSelectionListener(e -> {
    if (!e.getValueIsAdjusting() && tableCampaigns.getSelectedRow() != -1) {
        int modelRow = tableCampaigns.convertRowIndexToModel(tableCampaigns.getSelectedRow());
        int selectedId = (int) tableModel.getValueAt(modelRow, 0);

        // Tìm đối tượng Campaign đầy đủ từ danh sách đã lưu
        Campaign selectedCampaign = currentCampaigns.stream()
                .filter(c -> c.getId() == selectedId)
                .findFirst()
                .orElse(null);

        if (selectedCampaign != null) {
            txtTitle.setText(selectedCampaign.getTitle());
            txtDescription.setText(selectedCampaign.getDescription()); // Lấy được description cũ
            // Format lại số tiền về chuỗi không chứa dấu phẩy để dễ edit
            txtTargetAmount.setText(String.format("%.0f", selectedCampaign.getTargetAmount()));
            txtStartDate.setText(selectedCampaign.getStartDate().toString());
            txtEndDate.setText(selectedCampaign.getEndDate().toString());
        }
    }
});

// Sự kiện 2: Xử lý khi nhấn nút Sửa
            btnEdit.addActionListener(e -> {
            int row = tableCampaigns.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn một chiến dịch từ bảng để sửa!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (txtTitle.getText().trim().isEmpty() || txtTargetAmount.getText().trim().isEmpty() || txtStartDate.getText().trim().isEmpty() || txtEndDate.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin bắt buộc.");
                return;
            }

            int modelRow = tableCampaigns.convertRowIndexToModel(row);
            int selectedId = (int) tableModel.getValueAt(modelRow, 0);

            Campaign selectedCampaign = currentCampaigns.stream()
            .filter(c -> c.getId() == selectedId)
            .findFirst()
            .orElse(null);

            if (selectedCampaign != null) {
            boolean success = campaignController.updateCampaign(
                this, 
                selectedCampaign, // Truyền thẳng object cũ sang
                txtTitle.getText(), 
                txtDescription.getText(), 
                txtTargetAmount.getText(), 
                txtStartDate.getText(), 
                txtEndDate.getText()
            );

            if (success) { 
                clearForm(); 
                loadTableData(); 
                tableCampaigns.clearSelection();
            }
        }
    });

        // Thay đổi trạng thái
        btnChangeStatus.addActionListener(e -> {
            int row = tableCampaigns.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn chiến dịch!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int modelRow = tableCampaigns.convertRowIndexToModel(row);
            int id = (int) tableModel.getValueAt(modelRow, 0);
            
            CampaignStatus[] statuses = CampaignStatus.values();
            String[] names = new String[statuses.length];
            for (int i = 0; i < statuses.length; i++) names[i] = statuses[i].getDisplayName();

            String selected = (String) JOptionPane.showInputDialog(this, "Chọn trạng thái mới:", "Cập nhật",
                JOptionPane.QUESTION_MESSAGE, null, names, names[0]);

            if (selected != null) {
                if (campaignController.changeCampaignStatus(this, id, CampaignStatus.fromString(selected))) loadTableData();
            }
        });

        btnRefresh.addActionListener(e -> loadTableData());
    }
}