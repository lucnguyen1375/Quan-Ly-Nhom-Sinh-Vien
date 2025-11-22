package org.example.ui;

import org.example.database.Database;
import org.example.model.SinhVien;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SinhVienFrame extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtHoTen;
    private JTextField txtDienThoai;
    private JTextField txtLop;
    private JTextField txtTimKiem;
    private int selectedMaSV = -1;

    public SinhVienFrame() {
        setTitle("Quản lý Sinh viên");
        setSize(900, 600);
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
        inputPanel.setBorder(BorderFactory.createTitledBorder("Thông tin Sinh viên"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Họ tên
        gbc.gridx = 0; gbc.gridy = 0;
        inputPanel.add(new JLabel("Họ tên:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        txtHoTen = new JTextField(20);
        inputPanel.add(txtHoTen, gbc);

        // Điện thoại
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        inputPanel.add(new JLabel("Điện thoại:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        txtDienThoai = new JTextField(20);
        inputPanel.add(txtDienThoai, gbc);

        // Lớp
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        inputPanel.add(new JLabel("Lớp:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        txtLop = new JTextField(20);
        inputPanel.add(txtLop, gbc);

        // Panel buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        JButton btnThem = new JButton("Thêm");
        JButton btnSua = new JButton("Sửa");
        JButton btnLamMoi = new JButton("Làm mới");

        btnThem.addActionListener(e -> themSinhVien());
        btnSua.addActionListener(e -> suaSinhVien());
        btnLamMoi.addActionListener(e -> {
            clearForm();
            loadData();
        });

        buttonPanel.add(btnThem);
        buttonPanel.add(btnSua);
        buttonPanel.add(btnLamMoi);

        // Panel tìm kiếm
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        searchPanel.setBorder(BorderFactory.createTitledBorder("Tìm kiếm"));
        searchPanel.add(new JLabel("Nhập họ tên hoặc số điện thoại:"));
        txtTimKiem = new JTextField(20);
        searchPanel.add(txtTimKiem);
        JButton btnTimKiem = new JButton("Tìm kiếm");
        btnTimKiem.addActionListener(e -> timKiemSinhVien());
        searchPanel.add(btnTimKiem);
        JButton btnHienThiTatCa = new JButton("Hiển thị tất cả");
        btnHienThiTatCa.addActionListener(e -> {
            txtTimKiem.setText("");
            loadData();
        });
        searchPanel.add(btnHienThiTatCa);

        // Thêm input panel, button panel và search panel vào panel trên
        JPanel topPanel = new JPanel(new BorderLayout());
        JPanel centerTopPanel = new JPanel(new BorderLayout());
        centerTopPanel.add(inputPanel, BorderLayout.CENTER);
        centerTopPanel.add(buttonPanel, BorderLayout.SOUTH);
        topPanel.add(centerTopPanel, BorderLayout.NORTH);
        topPanel.add(searchPanel, BorderLayout.SOUTH);

        // Bảng hiển thị
        String[] columns = {"Mã SV", "Họ tên", "Điện thoại", "Lớp"};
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
        scrollPane.setBorder(BorderFactory.createTitledBorder("Danh sách Sinh viên"));

        // Thêm vào main panel
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);
    }

    private boolean validateForm() {
        // Kiểm tra họ tên
        String hoTen = txtHoTen.getText().trim();
        if (hoTen.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Vui lòng nhập họ tên!",
                "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtHoTen.requestFocus();
            return false;
        }

        // Kiểm tra họ tên chỉ chứa chữ cái và khoảng trắng
        if (!hoTen.matches("^[a-zA-ZÀ-ỹ\\s]+$")) {
            JOptionPane.showMessageDialog(this,
                "Họ tên chỉ được chứa chữ cái và khoảng trắng!",
                "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtHoTen.requestFocus();
            return false;
        }

        // Kiểm tra điện thoại
        String dienThoai = txtDienThoai.getText().trim();
        if (dienThoai.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Vui lòng nhập số điện thoại!",
                "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtDienThoai.requestFocus();
            return false;
        }

        // Kiểm tra số điện thoại phải là số và có 10-11 chữ số
        if (!dienThoai.matches("^\\d{10,11}$")) {
            JOptionPane.showMessageDialog(this,
                "Số điện thoại phải có 10-11 chữ số!",
                "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtDienThoai.requestFocus();
            return false;
        }

        // Kiểm tra lớp
        if (txtLop.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Vui lòng nhập lớp!",
                "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtLop.requestFocus();
            return false;
        }

        return true;
    }

    private void themSinhVien() {
        if (!validateForm()) {
            return;
        }

        SinhVien sv = new SinhVien();
        sv.setHoTen(txtHoTen.getText().trim());
        sv.setDienThoai(txtDienThoai.getText().trim());
        sv.setLop(txtLop.getText().trim());

        if (Database.themSinhVien(sv)) {
            JOptionPane.showMessageDialog(this, "Thêm sinh viên thành công!");
            clearForm();
            loadData();
        } else {
            JOptionPane.showMessageDialog(this, "Lỗi khi thêm sinh viên!",
                "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void suaSinhVien() {
        if (selectedMaSV == -1) {
            JOptionPane.showMessageDialog(this,
                "Vui lòng chọn sinh viên cần sửa!",
                "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!validateForm()) {
            return;
        }

        SinhVien sv = new SinhVien();
        sv.setMaSV(selectedMaSV);
        sv.setHoTen(txtHoTen.getText().trim());
        sv.setDienThoai(txtDienThoai.getText().trim());
        sv.setLop(txtLop.getText().trim());

        if (Database.suaSinhVien(sv)) {
            JOptionPane.showMessageDialog(this, "Sửa sinh viên thành công!");
            clearForm();
            loadData();
        } else {
            JOptionPane.showMessageDialog(this, "Lỗi khi sửa sinh viên!",
                "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void timKiemSinhVien() {
        String keyword = txtTimKiem.getText().trim();
        if (keyword.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Vui lòng nhập từ khóa tìm kiếm!",
                "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        tableModel.setRowCount(0);
        List<SinhVien> list = Database.timKiemSinhVien(keyword);

        if (list.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Không tìm thấy sinh viên nào!",
                "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        }

        for (SinhVien sv : list) {
            tableModel.addRow(new Object[]{
                sv.getMaSV(),
                sv.getHoTen(),
                sv.getDienThoai(),
                sv.getLop()
            });
        }
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<SinhVien> list = Database.layDanhSachSinhVien();
        for (SinhVien sv : list) {
            tableModel.addRow(new Object[]{
                sv.getMaSV(),
                sv.getHoTen(),
                sv.getDienThoai(),
                sv.getLop()
            });
        }
    }

    private void fillFormFromSelectedRow() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            selectedMaSV = (int) tableModel.getValueAt(selectedRow, 0);
            txtHoTen.setText(tableModel.getValueAt(selectedRow, 1).toString());
            txtDienThoai.setText(tableModel.getValueAt(selectedRow, 2).toString());
            txtLop.setText(tableModel.getValueAt(selectedRow, 3).toString());
        }
    }

    private void clearForm() {
        selectedMaSV = -1;
        txtHoTen.setText("");
        txtDienThoai.setText("");
        txtLop.setText("");
        table.clearSelection();
    }
}

