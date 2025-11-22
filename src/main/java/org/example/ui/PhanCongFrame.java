package org.example.ui;

import org.example.database.Database;
import org.example.model.BaiTapNhom;
import org.example.model.PhanCong;
import org.example.model.SinhVien;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PhanCongFrame extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private JComboBox<SinhVien> cbSinhVien;
    private JComboBox<BaiTapNhom> cbBaiTap;
    private JTextField txtSoNgay;
    private JTextField txtViTri;
    private JTextField txtTimKiemHoTen;
    private JTextField txtTimKiemSoNgay;
    private JComboBox<String> cbTimKiemBaiTap;
    private JComboBox<String> cbTimKiemSinhVien;

    public PhanCongFrame() {
        setTitle("Quản lý Phân công");
        setSize(1000, 700);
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
        inputPanel.setBorder(BorderFactory.createTitledBorder("Thông tin Phân công"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Sinh viên
        gbc.gridx = 0; gbc.gridy = 0;
        inputPanel.add(new JLabel("Sinh viên:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        cbSinhVien = new JComboBox<>();
        loadSinhVienComboBox();
        inputPanel.add(cbSinhVien, gbc);

        // Bài tập
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        inputPanel.add(new JLabel("Bài tập:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        cbBaiTap = new JComboBox<>();
        loadBaiTapComboBox();
        inputPanel.add(cbBaiTap, gbc);

        // Số ngày tham gia
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        inputPanel.add(new JLabel("Số ngày tham gia:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        txtSoNgay = new JTextField(20);
        inputPanel.add(txtSoNgay, gbc);

        // Vị trí công việc
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        inputPanel.add(new JLabel("Vị trí công việc:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        txtViTri = new JTextField(20);
        inputPanel.add(txtViTri, gbc);

        // Panel buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        JButton btnThem = new JButton("Thêm phân công");
        JButton btnLamMoi = new JButton("Làm mới");

        btnThem.addActionListener(e -> themPhanCong());
        btnLamMoi.addActionListener(e -> {
            clearForm();
            loadData();
            loadSinhVienComboBox();
            loadBaiTapComboBox();
        });

        buttonPanel.add(btnThem);
        buttonPanel.add(btnLamMoi);

        // Panel tìm kiếm 1 (theo họ tên và số ngày)
        JPanel searchPanel1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        searchPanel1.setBorder(BorderFactory.createTitledBorder("Tìm kiếm theo họ tên hoặc số ngày"));
        searchPanel1.add(new JLabel("Họ tên:"));
        txtTimKiemHoTen = new JTextField(15);
        searchPanel1.add(txtTimKiemHoTen);
        searchPanel1.add(new JLabel("Số ngày:"));
        txtTimKiemSoNgay = new JTextField(10);
        searchPanel1.add(txtTimKiemSoNgay);
        JButton btnTimKiem1 = new JButton("Tìm kiếm");
        btnTimKiem1.addActionListener(e -> timKiemPhanCong());
        searchPanel1.add(btnTimKiem1);

        // Panel tìm kiếm 2 (theo ComboBox)
        JPanel searchPanel2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        searchPanel2.setBorder(BorderFactory.createTitledBorder("Tìm kiếm theo tên bài tập và sinh viên"));
        searchPanel2.add(new JLabel("Bài tập:"));
        cbTimKiemBaiTap = new JComboBox<>();
        cbTimKiemBaiTap.addItem("Tất cả");
        searchPanel2.add(cbTimKiemBaiTap);
        searchPanel2.add(new JLabel("Sinh viên:"));
        cbTimKiemSinhVien = new JComboBox<>();
        cbTimKiemSinhVien.addItem("Tất cả");
        searchPanel2.add(cbTimKiemSinhVien);
        JButton btnTimKiem2 = new JButton("Tìm kiếm");
        btnTimKiem2.addActionListener(e -> timKiemTheoComboBox());
        searchPanel2.add(btnTimKiem2);

        JButton btnHienThiTatCa = new JButton("Hiển thị tất cả");
        btnHienThiTatCa.addActionListener(e -> {
            txtTimKiemHoTen.setText("");
            txtTimKiemSoNgay.setText("");
            cbTimKiemBaiTap.setSelectedIndex(0);
            cbTimKiemSinhVien.setSelectedIndex(0);
            loadData();
        });
        searchPanel2.add(btnHienThiTatCa);

        // Load dữ liệu cho ComboBox tìm kiếm
        loadSearchComboBoxes();

        // Thêm vào panel trên
        JPanel topPanel = new JPanel(new BorderLayout());
        JPanel centerTopPanel = new JPanel(new BorderLayout());
        centerTopPanel.add(inputPanel, BorderLayout.CENTER);
        centerTopPanel.add(buttonPanel, BorderLayout.SOUTH);
        topPanel.add(centerTopPanel, BorderLayout.NORTH);

        JPanel searchPanelContainer = new JPanel(new GridLayout(2, 1, 5, 5));
        searchPanelContainer.add(searchPanel1);
        searchPanelContainer.add(searchPanel2);
        topPanel.add(searchPanelContainer, BorderLayout.SOUTH);

        // Bảng hiển thị
        String[] columns = {"Mã PC", "Mã SV", "Tên SV", "Mã BT", "Tên BT", "Số ngày", "Vị trí"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Danh sách Phân công"));

        // Thêm vào main panel
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);
    }

    private void loadSinhVienComboBox() {
        cbSinhVien.removeAllItems();
        List<SinhVien> list = Database.layDanhSachSinhVien();
        for (SinhVien sv : list) {
            cbSinhVien.addItem(sv);
        }
    }

    private void loadBaiTapComboBox() {
        cbBaiTap.removeAllItems();
        List<BaiTapNhom> list = Database.layDanhSachBaiTap();
        for (BaiTapNhom bt : list) {
            cbBaiTap.addItem(bt);
        }
    }

    private void loadSearchComboBoxes() {
        // Load bài tập
        cbTimKiemBaiTap.removeAllItems();
        cbTimKiemBaiTap.addItem("Tất cả");
        List<BaiTapNhom> listBT = Database.layDanhSachBaiTap();
        for (BaiTapNhom bt : listBT) {
            cbTimKiemBaiTap.addItem(bt.getTenBaiTap());
        }

        // Load sinh viên
        cbTimKiemSinhVien.removeAllItems();
        cbTimKiemSinhVien.addItem("Tất cả");
        List<SinhVien> listSV = Database.layDanhSachSinhVien();
        for (SinhVien sv : listSV) {
            cbTimKiemSinhVien.addItem(sv.getHoTen());
        }
    }

    private boolean validateForm() {
        // Kiểm tra sinh viên
        if (cbSinhVien.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this,
                "Vui lòng chọn sinh viên!",
                "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Kiểm tra bài tập
        if (cbBaiTap.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this,
                "Vui lòng chọn bài tập!",
                "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Kiểm tra số ngày
        String soNgayStr = txtSoNgay.getText().trim();
        if (soNgayStr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Vui lòng nhập số ngày tham gia!",
                "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtSoNgay.requestFocus();
            return false;
        }

        try {
            int soNgay = Integer.parseInt(soNgayStr);
            BaiTapNhom selectedBT = (BaiTapNhom) cbBaiTap.getSelectedItem();

            if (soNgay <= 0) {
                JOptionPane.showMessageDialog(this,
                    "Số ngày tham gia phải lớn hơn 0!",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
                txtSoNgay.requestFocus();
                return false;
            }

            if (soNgay > selectedBT.getTongThoiGian()) {
                JOptionPane.showMessageDialog(this,
                    "Số ngày tham gia không được lớn hơn tổng thời gian của bài tập ("
                    + selectedBT.getTongThoiGian() + " ngày)!",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
                txtSoNgay.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Số ngày tham gia phải là số nguyên!",
                "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtSoNgay.requestFocus();
            return false;
        }

        // Kiểm tra vị trí
        if (txtViTri.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Vui lòng nhập vị trí công việc!",
                "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtViTri.requestFocus();
            return false;
        }

        return true;
    }

    private void themPhanCong() {
        if (!validateForm()) {
            return;
        }

        SinhVien sv = (SinhVien) cbSinhVien.getSelectedItem();
        BaiTapNhom bt = (BaiTapNhom) cbBaiTap.getSelectedItem();
        String viTri = txtViTri.getText().trim();

        // Kiểm tra trùng lặp
        if (Database.kiemTraPhanCongTonTai(sv.getMaSV(), bt.getMaBaiTap(), viTri)) {
            JOptionPane.showMessageDialog(this,
                "Sinh viên này đã được phân công bài tập này với vị trí công việc này!",
                "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        PhanCong pc = new PhanCong();
        pc.setMaSV(sv.getMaSV());
        pc.setMaBaiTap(bt.getMaBaiTap());
        pc.setSoNgayThamGia(Integer.parseInt(txtSoNgay.getText().trim()));
        pc.setViTriCongViec(viTri);

        if (Database.themPhanCong(pc)) {
            JOptionPane.showMessageDialog(this, "Thêm phân công thành công!");
            clearForm();
            loadData();
        } else {
            JOptionPane.showMessageDialog(this, "Lỗi khi thêm phân công!",
                "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void timKiemPhanCong() {
        String hoTen = txtTimKiemHoTen.getText().trim();
        String soNgayStr = txtTimKiemSoNgay.getText().trim();
        Integer soNgay = null;

        if (!soNgayStr.isEmpty()) {
            try {
                soNgay = Integer.parseInt(soNgayStr);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this,
                    "Số ngày phải là số nguyên!",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        if (hoTen.isEmpty() && soNgay == null) {
            JOptionPane.showMessageDialog(this,
                "Vui lòng nhập ít nhất một tiêu chí tìm kiếm!",
                "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        tableModel.setRowCount(0);
        List<PhanCong> list = Database.timKiemPhanCong(
            hoTen.isEmpty() ? null : hoTen,
            soNgay
        );

        if (list.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Không tìm thấy phân công nào!",
                "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        }

        for (PhanCong pc : list) {
            tableModel.addRow(new Object[]{
                pc.getMaPhanCong(),
                pc.getMaSV(),
                pc.getTenSinhVien(),
                pc.getMaBaiTap(),
                pc.getTenBaiTap(),
                pc.getSoNgayThamGia(),
                pc.getViTriCongViec()
            });
        }
    }

    private void timKiemTheoComboBox() {
        String tenBaiTap = (String) cbTimKiemBaiTap.getSelectedItem();
        String hoTenSV = (String) cbTimKiemSinhVien.getSelectedItem();

        tableModel.setRowCount(0);
        List<PhanCong> list = Database.timKiemPhanCongTheoComboBox(tenBaiTap, hoTenSV);

        if (list.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Không tìm thấy phân công nào!",
                "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        }

        for (PhanCong pc : list) {
            tableModel.addRow(new Object[]{
                pc.getMaPhanCong(),
                pc.getMaSV(),
                pc.getTenSinhVien(),
                pc.getMaBaiTap(),
                pc.getTenBaiTap(),
                pc.getSoNgayThamGia(),
                pc.getViTriCongViec()
            });
        }
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<PhanCong> list = Database.layDanhSachPhanCong();
        for (PhanCong pc : list) {
            tableModel.addRow(new Object[]{
                pc.getMaPhanCong(),
                pc.getMaSV(),
                pc.getTenSinhVien(),
                pc.getMaBaiTap(),
                pc.getTenBaiTap(),
                pc.getSoNgayThamGia(),
                pc.getViTriCongViec()
            });
        }
    }

    private void clearForm() {
        if (cbSinhVien.getItemCount() > 0) {
            cbSinhVien.setSelectedIndex(0);
        }
        if (cbBaiTap.getItemCount() > 0) {
            cbBaiTap.setSelectedIndex(0);
        }
        txtSoNgay.setText("");
        txtViTri.setText("");
    }
}

