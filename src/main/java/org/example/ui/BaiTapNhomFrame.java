package org.example.ui;

import org.example.database.Database;
import org.example.model.BaiTapNhom;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BaiTapNhomFrame extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtTenBaiTap;
    private JComboBox<String> cbKieuBaiTap;
    private JTextField txtTongThoiGian;

    public BaiTapNhomFrame() {
        setTitle("Quản lý Bài tập Nhóm");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();
        loadData();
    }

    private void initComponents() {
        // Panel chính
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel nhập liệu
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBorder(BorderFactory.createTitledBorder("Thông tin Bài tập"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Tên bài tập
        gbc.gridx = 0; gbc.gridy = 0;
        inputPanel.add(new JLabel("Tên bài tập:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        txtTenBaiTap = new JTextField(20);
        inputPanel.add(txtTenBaiTap, gbc);

        // Kiểu bài tập
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        inputPanel.add(new JLabel("Kiểu bài tập:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        cbKieuBaiTap = new JComboBox<>(new String[]{"BT nhỏ", "BT lớn", "BT chuyên đề"});
        inputPanel.add(cbKieuBaiTap, gbc);

        // Tổng thời gian
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        inputPanel.add(new JLabel("Tổng thời gian (ngày):"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        txtTongThoiGian = new JTextField(20);
        inputPanel.add(txtTongThoiGian, gbc);

        // Panel buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        JButton btnThem = new JButton("Thêm");
        JButton btnXoa = new JButton("Xóa");
        JButton btnLamMoi = new JButton("Làm mới");

        btnThem.addActionListener(e -> themBaiTap());
        btnXoa.addActionListener(e -> xoaBaiTap());
        btnLamMoi.addActionListener(e -> {
            clearForm();
            loadData();
        });

        buttonPanel.add(btnThem);
        buttonPanel.add(btnXoa);
        buttonPanel.add(btnLamMoi);

        // Thêm input panel và button panel vào panel trên
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(inputPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Bảng hiển thị
        String[] columns = {"Mã BT", "Tên bài tập", "Kiểu bài tập", "Tổng thời gian (ngày)"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                fillFormFromSelectedRow();
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Danh sách Bài tập"));

        // Thêm vào main panel
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);
    }

    private boolean validateForm() {
        // Kiểm tra tên bài tập
        if (txtTenBaiTap.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Vui lòng nhập tên bài tập!",
                "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtTenBaiTap.requestFocus();
            return false;
        }

        // Kiểm tra tổng thời gian
        String thoiGianStr = txtTongThoiGian.getText().trim();
        if (thoiGianStr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Vui lòng nhập tổng thời gian!",
                "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtTongThoiGian.requestFocus();
            return false;
        }

        try {
            int thoiGian = Integer.parseInt(thoiGianStr);
            if (thoiGian <= 0) {
                JOptionPane.showMessageDialog(this,
                    "Tổng thời gian phải lớn hơn 0!",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
                txtTongThoiGian.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Tổng thời gian phải là số nguyên!",
                "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtTongThoiGian.requestFocus();
            return false;
        }

        return true;
    }

    private void themBaiTap() {
        if (!validateForm()) {
            return;
        }

        BaiTapNhom bt = new BaiTapNhom();
        bt.setTenBaiTap(txtTenBaiTap.getText().trim());
        bt.setKieuBaiTap((String) cbKieuBaiTap.getSelectedItem());
        bt.setTongThoiGian(Integer.parseInt(txtTongThoiGian.getText().trim()));

        if (Database.themBaiTap(bt)) {
            JOptionPane.showMessageDialog(this, "Thêm bài tập thành công!");
            clearForm();
            loadData();
        } else {
            JOptionPane.showMessageDialog(this, "Lỗi khi thêm bài tập!",
                "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void xoaBaiTap() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                "Vui lòng chọn bài tập cần xóa!",
                "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
            "Bạn có chắc chắn muốn xóa bài tập này?",
            "Xác nhận", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            int maBaiTap = (int) tableModel.getValueAt(selectedRow, 0);
            if (Database.xoaBaiTap(maBaiTap)) {
                JOptionPane.showMessageDialog(this, "Xóa bài tập thành công!");
                clearForm();
                loadData();
            } else {
                JOptionPane.showMessageDialog(this, "Lỗi khi xóa bài tập!",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<BaiTapNhom> list = Database.layDanhSachBaiTap();
        for (BaiTapNhom bt : list) {
            tableModel.addRow(new Object[]{
                bt.getMaBaiTap(),
                bt.getTenBaiTap(),
                bt.getKieuBaiTap(),
                bt.getTongThoiGian()
            });
        }
    }

    private void fillFormFromSelectedRow() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            txtTenBaiTap.setText(tableModel.getValueAt(selectedRow, 1).toString());
            cbKieuBaiTap.setSelectedItem(tableModel.getValueAt(selectedRow, 2).toString());
            txtTongThoiGian.setText(tableModel.getValueAt(selectedRow, 3).toString());
        }
    }

    private void clearForm() {
        txtTenBaiTap.setText("");
        cbKieuBaiTap.setSelectedIndex(0);
        txtTongThoiGian.setText("");
        table.clearSelection();
    }
}

