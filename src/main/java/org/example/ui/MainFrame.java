package org.example.ui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("Hệ thống Quản lý Nhóm Sinh viên");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {
        // Panel chính
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Tiêu đề
        JLabel titleLabel = new JLabel("HỆ THỐNG QUẢN LÝ NHÓM SINH VIÊN", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(0, 102, 204));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // Panel menu
        JPanel menuPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        // Các nút chức năng
        JButton btnBaiTap = createStyledButton("QUẢN LÝ BÀI TẬP NHÓM");
        JButton btnSinhVien = createStyledButton("QUẢN LÝ SINH VIÊN");
        JButton btnPhanCong = createStyledButton("QUẢN LÝ PHÂN CÔNG");
        JButton btnThoat = createStyledButton("THOÁT");

        // Set màu cho nút thoát
        btnThoat.setBackground(new Color(220, 53, 69));

        // Thêm sự kiện
        btnBaiTap.addActionListener(e -> {
            BaiTapNhomFrame frame = new BaiTapNhomFrame();
            frame.setVisible(true);
        });

        btnSinhVien.addActionListener(e -> {
            SinhVienFrame frame = new SinhVienFrame();
            frame.setVisible(true);
        });

        btnPhanCong.addActionListener(e -> {
            PhanCongFrame frame = new PhanCongFrame();
            frame.setVisible(true);
        });

        btnThoat.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Bạn có chắc chắn muốn thoát?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        menuPanel.add(btnBaiTap);
        menuPanel.add(btnSinhVien);
        menuPanel.add(btnPhanCong);
        menuPanel.add(btnThoat);

        mainPanel.add(menuPanel, BorderLayout.CENTER);

        // Thông tin footer
        JLabel footerLabel = new JLabel("© 2025 - Hệ thống Quản lý Nhóm Sinh viên", JLabel.CENTER);
        footerLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        footerLabel.setForeground(Color.GRAY);
        mainPanel.add(footerLabel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(new Color(0, 123, 255));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hiệu ứng hover
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (button.getBackground().equals(new Color(0, 123, 255))) {
                    button.setBackground(new Color(0, 105, 217));
                } else if (button.getBackground().equals(new Color(220, 53, 69))) {
                    button.setBackground(new Color(200, 35, 51));
                }
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                if (text.equals("THOÁT")) {
                    button.setBackground(new Color(220, 53, 69));
                } else {
                    button.setBackground(new Color(0, 123, 255));
                }
            }
        });

        return button;
    }
}

