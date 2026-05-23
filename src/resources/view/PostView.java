package resources.view;

import main.controllers.AuthController;
import main.controllers.CampaignController;
import main.controllers.PostController;
import main.model.Campaign.Campaign;
import main.model.Post.Post;
import main.services.impl.CampaignServiceImpl;
import main.services.impl.PostServiceImpl;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PostView extends JPanel {
    private JComboBox<String> cbxCampaigns;
    private JTextField txtTitle;
    private JTextArea txtContent;
    private JCheckBox chkPublished;
    private JTable tablePosts;
    private DefaultTableModel tableModel;
    private JButton btnDelete;
    private JButton btnView;
    private List<Post> currentPosts;

    private final PostController postController;
    private final CampaignController campaignController;
    private List<Campaign> listCampaigns;

    public PostView() {
        this.postController = new PostController(new PostServiceImpl());
        this.campaignController = new CampaignController(new CampaignServiceImpl());

        setLayout(new BorderLayout(15, 15));
        setBorder(new EmptyBorder(20, 20, 20, 20));
        setBackground(new Color(248, 249, 250));

        initForm();
        initTable();
        initActionButtons();
        refreshData();
    }

    private void initForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        
        // Thiết kế TitledBorder hiện đại hơn
        TitledBorder titledBorder = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230), 1), " SOẠN THẢO BÀI VIẾT ");
        titledBorder.setTitleFont(new Font("Segoe UI", Font.BOLD, 14));
        titledBorder.setTitleColor(new Color(108, 117, 125));
        
        form.setBorder(BorderFactory.createCompoundBorder(titledBorder, new EmptyBorder(15, 15, 15, 15)));
        
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 8, 8, 8);
        g.fill = GridBagConstraints.HORIZONTAL;

        // Label và ComboBox
        g.gridx = 0; g.gridy = 0;
        JLabel lblCamp = new JLabel("Chiến dịch:");
        lblCamp.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblCamp, g);
        
        g.gridx = 1; g.weightx = 1.0;
        cbxCampaigns = new JComboBox<>();
        cbxCampaigns.setPreferredSize(new Dimension(0, 35));
        form.add(cbxCampaigns, g);

        // Label và Title
        g.gridx = 0; g.gridy = 1; g.weightx = 0;
        JLabel lblTitle = new JLabel("Tiêu đề:");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblTitle, g);
        
        g.gridx = 1; g.weightx = 1.0;
        txtTitle = new JTextField();
        txtTitle.setPreferredSize(new Dimension(0, 35));
        form.add(txtTitle, g);

        // Label và Content
        g.gridx = 0; g.gridy = 2; g.weightx = 0;
        g.anchor = GridBagConstraints.NORTH;
        JLabel lblContent = new JLabel("Nội dung:");
        lblContent.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblContent, g);
        
        g.gridx = 1;
        txtContent = new JTextArea(5, 20);
        txtContent.setLineWrap(true);
        txtContent.setWrapStyleWord(true);
        txtContent.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        JScrollPane scrollArea = new JScrollPane(txtContent);
        scrollArea.setPreferredSize(new Dimension(0, 100));
        form.add(scrollArea, g);

        // Checkbox
        g.gridx = 1; g.gridy = 3;
        chkPublished = new JCheckBox("Công khai bài viết này ngay khi đăng");
        chkPublished.setBackground(Color.WHITE);
        chkPublished.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        form.add(chkPublished, g);

        // Button Đăng bài
        g.gridy = 4;
        JButton btnPost = new JButton("ĐĂNG BÀI VIẾT");
        btnPost.setBackground(new Color(23, 162, 184));
        btnPost.setForeground(Color.WHITE);
        btnPost.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnPost.setFocusPainted(false);
        btnPost.setOpaque(true);
        btnPost.setBorderPainted(false);
        btnPost.setPreferredSize(new Dimension(0, 40));
        form.add(btnPost, g);

        btnPost.addActionListener(e -> {
            int idx = cbxCampaigns.getSelectedIndex();
            if (idx == -1) return;
            int adminId = AuthController.currentUser.getId();
            boolean ok = postController.createPost(this, listCampaigns.get(idx).getId(),
                    adminId, txtTitle.getText(), txtContent.getText(), "", chkPublished.isSelected());
            if (ok) {
                txtTitle.setText("");
                txtContent.setText("");
                refreshData();
            }
        });

        add(form, BorderLayout.NORTH);
    }

    private void initTable() {
        tableModel = new DefaultTableModel(new String[]{"ID", "Tiêu đề bài viết", "Ngày tạo", "Trạng thái"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        
        tablePosts = new JTable(tableModel);
        tablePosts.setRowHeight(30);
        tablePosts.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tablePosts.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tablePosts.getTableHeader().setBackground(new Color(240, 240, 240));
        tablePosts.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablePosts.setGridColor(new Color(235, 235, 235));

        // Căn giữa cột ID và Trạng thái
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        tablePosts.getColumnModel().getColumn(0).setPreferredWidth(50);
        tablePosts.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        tablePosts.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);

        JScrollPane scrollTable = new JScrollPane(tablePosts);
        scrollTable.getViewport().setBackground(Color.WHITE);
        scrollTable.setBorder(BorderFactory.createLineBorder(new Color(230, 230, 230)));
        
        add(scrollTable, BorderLayout.CENTER);
    }

    private void refreshData() {
        cbxCampaigns.removeAllItems();
        listCampaigns = campaignController.loadAllCampaigns(this);
        if (listCampaigns != null) {
            for (Campaign c : listCampaigns) cbxCampaigns.addItem(c.getTitle());
        }

        tableModel.setRowCount(0);
        currentPosts = postController.loadAllPosts(this);

        if (currentPosts != null) {
            for (Post p : currentPosts) {
                tableModel.addRow(new Object[]{
                        p.getId(),
                        p.getTitle(),
                        p.getCreatedAt(),
                        p.isPublished() ? "● Đã đăng" : "○ Bản nháp"
                });
            }
        }
    }

    private void initActionButtons() {
        JPanel pnlActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        pnlActions.setBackground(new Color(248, 249, 250));

        btnView = new JButton(" Xem chi tiết ");
        styleButton(btnView, new Color(0, 123, 255));

        btnDelete = new JButton(" Xóa bài viết ");
        styleButton(btnDelete, new Color(220, 53, 69));

        btnDelete.addActionListener(e -> {
            int selectedRow = tablePosts.getSelectedRow();
            if (selectedRow != -1) {
                int id = (int) tableModel.getValueAt(selectedRow, 0);
                int confirm = JOptionPane.showConfirmDialog(this, 
                        "Bạn có chắc chắn muốn xóa bài viết ID: " + id + "?", "Xác nhận", JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {
                    if (postController.deletePost(this, id)) {
                        txtTitle.setText("");
                        txtContent.setText("");
                        chkPublished.setSelected(false);
                        if (cbxCampaigns.getItemCount() > 0) cbxCampaigns.setSelectedIndex(0);
                        refreshData();
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn bài viết cần xóa trong bảng!");
            }
        });

        btnView.addActionListener(e -> {
            int selectedRow = tablePosts.getSelectedRow();
            if (selectedRow == -1) return;
            int selectedId = (int) tableModel.getValueAt(selectedRow, 0);
            for (Post p : currentPosts) {
                if (p.getId() == selectedId) {
                    txtTitle.setText(p.getTitle());
                    txtContent.setText(p.getContent());
                    chkPublished.setSelected(p.isPublished());
                    for (int i = 0; i < listCampaigns.size(); i++) {
                        if (listCampaigns.get(i).getId() == p.getCampaignId()) {
                            cbxCampaigns.setSelectedIndex(i);
                            break;
                        }
                    }
                    break;
                }
            }
        });

        pnlActions.add(btnView);
        pnlActions.add(btnDelete);
        add(pnlActions, BorderLayout.SOUTH);
    }

    private void styleButton(JButton btn, Color bg) {
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setPreferredSize(new Dimension(130, 35));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}