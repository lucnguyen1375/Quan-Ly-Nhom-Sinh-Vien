package org.example.database;

import org.example.model.BaiTapNhom;
import org.example.model.PhanCong;
import org.example.model.SinhVien;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Database {
    // Cấu hình kết nối SQL Server
    private static final String DB_URL = "jdbc:sqlserver://localhost:1433;databaseName=quan_ly_nhom_sinh_vien;encrypt=true;trustServerCertificate=true";
    private static final String DB_USER = "root"; // Thay đổi username của bạn
    private static final String DB_PASSWORD = "root"; // Thay đổi password của bạn
    private static Connection connection;

    // Kết nối database
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi kết nối database: " + e.getMessage());
            e.printStackTrace();
        }
        return connection;
    }

    // Khởi tạo database và các bảng
    public static void initDatabase() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            // Tạo bảng BaiTapNhom
            String createBaiTapTable = "IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'BaiTapNhom') " +
                    "CREATE TABLE BaiTapNhom (" +
                    "maBaiTap INT PRIMARY KEY IDENTITY(100,1), " +
                    "tenBaiTap NVARCHAR(255) NOT NULL, " +
                    "kieuBaiTap NVARCHAR(50) NOT NULL, " +
                    "tongThoiGian INT NOT NULL)";
            stmt.execute(createBaiTapTable);

            // Tạo bảng SinhVien
            String createSinhVienTable = "IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'SinhVien') " +
                    "CREATE TABLE SinhVien (" +
                    "maSV INT PRIMARY KEY IDENTITY(10000,1), " +
                    "hoTen NVARCHAR(255) NOT NULL, " +
                    "dienThoai NVARCHAR(20) NOT NULL, " +
                    "lop NVARCHAR(50) NOT NULL)";
            stmt.execute(createSinhVienTable);

            // Tạo bảng PhanCong
            String createPhanCongTable = "IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'PhanCong') " +
                    "CREATE TABLE PhanCong (" +
                    "maPhanCong INT PRIMARY KEY IDENTITY(1,1), " +
                    "maSV INT NOT NULL, " +
                    "maBaiTap INT NOT NULL, " +
                    "soNgayThamGia INT NOT NULL, " +
                    "viTriCongViec NVARCHAR(255) NOT NULL, " +
                    "FOREIGN KEY(maSV) REFERENCES SinhVien(maSV), " +
                    "FOREIGN KEY(maBaiTap) REFERENCES BaiTapNhom(maBaiTap), " +
                    "CONSTRAINT UQ_PhanCong UNIQUE(maSV, maBaiTap, viTriCongViec))";
            stmt.execute(createPhanCongTable);


        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ==================== BÀI TẬP NHÓM ====================

    public static boolean themBaiTap(BaiTapNhom baiTap) {
        String sql = "INSERT INTO BaiTapNhom (tenBaiTap, kieuBaiTap, tongThoiGian) VALUES (?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, baiTap.getTenBaiTap());
            pstmt.setString(2, baiTap.getKieuBaiTap());
            pstmt.setInt(3, baiTap.getTongThoiGian());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean xoaBaiTap(int maBaiTap) {
        String sql = "DELETE FROM BaiTapNhom WHERE maBaiTap = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, maBaiTap);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static List<BaiTapNhom> layDanhSachBaiTap() {
        List<BaiTapNhom> list = new ArrayList<>();
        String sql = "SELECT * FROM BaiTapNhom ORDER BY maBaiTap";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                BaiTapNhom bt = new BaiTapNhom();
                bt.setMaBaiTap(rs.getInt("maBaiTap"));
                bt.setTenBaiTap(rs.getString("tenBaiTap"));
                bt.setKieuBaiTap(rs.getString("kieuBaiTap"));
                bt.setTongThoiGian(rs.getInt("tongThoiGian"));
                list.add(bt);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static BaiTapNhom layBaiTapTheoMa(int maBaiTap) {
        String sql = "SELECT * FROM BaiTapNhom WHERE maBaiTap = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, maBaiTap);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                BaiTapNhom bt = new BaiTapNhom();
                bt.setMaBaiTap(rs.getInt("maBaiTap"));
                bt.setTenBaiTap(rs.getString("tenBaiTap"));
                bt.setKieuBaiTap(rs.getString("kieuBaiTap"));
                bt.setTongThoiGian(rs.getInt("tongThoiGian"));
                return bt;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // ==================== SINH VIÊN ====================

    public static boolean themSinhVien(SinhVien sv) {
        String sql = "INSERT INTO SinhVien (hoTen, dienThoai, lop) VALUES (?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, sv.getHoTen());
            pstmt.setString(2, sv.getDienThoai());
            pstmt.setString(3, sv.getLop());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean suaSinhVien(SinhVien sv) {
        String sql = "UPDATE SinhVien SET hoTen = ?, dienThoai = ?, lop = ? WHERE maSV = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, sv.getHoTen());
            pstmt.setString(2, sv.getDienThoai());
            pstmt.setString(3, sv.getLop());
            pstmt.setInt(4, sv.getMaSV());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static List<SinhVien> layDanhSachSinhVien() {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM SinhVien ORDER BY maSV";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                SinhVien sv = new SinhVien();
                sv.setMaSV(rs.getInt("maSV"));
                sv.setHoTen(rs.getString("hoTen"));
                sv.setDienThoai(rs.getString("dienThoai"));
                sv.setLop(rs.getString("lop"));
                list.add(sv);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static List<SinhVien> timKiemSinhVien(String keyword) {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM SinhVien WHERE hoTen LIKE ? OR dienThoai LIKE ? ORDER BY maSV";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            String searchPattern = "%" + keyword + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                SinhVien sv = new SinhVien();
                sv.setMaSV(rs.getInt("maSV"));
                sv.setHoTen(rs.getString("hoTen"));
                sv.setDienThoai(rs.getString("dienThoai"));
                sv.setLop(rs.getString("lop"));
                list.add(sv);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ==================== PHÂN CÔNG ====================

    public static boolean themPhanCong(PhanCong pc) {
        String sql = "INSERT INTO PhanCong (maSV, maBaiTap, soNgayThamGia, viTriCongViec) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, pc.getMaSV());
            pstmt.setInt(2, pc.getMaBaiTap());
            pstmt.setInt(3, pc.getSoNgayThamGia());
            pstmt.setString(4, pc.getViTriCongViec());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static List<PhanCong> layDanhSachPhanCong() {
        List<PhanCong> list = new ArrayList<>();
        String sql = "SELECT pc.*, sv.hoTen, bt.tenBaiTap " +
                     "FROM PhanCong pc " +
                     "JOIN SinhVien sv ON pc.maSV = sv.maSV " +
                     "JOIN BaiTapNhom bt ON pc.maBaiTap = bt.maBaiTap " +
                     "ORDER BY pc.maPhanCong";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                PhanCong pc = new PhanCong();
                pc.setMaPhanCong(rs.getInt("maPhanCong"));
                pc.setMaSV(rs.getInt("maSV"));
                pc.setMaBaiTap(rs.getInt("maBaiTap"));
                pc.setSoNgayThamGia(rs.getInt("soNgayThamGia"));
                pc.setViTriCongViec(rs.getString("viTriCongViec"));
                pc.setTenSinhVien(rs.getString("hoTen"));
                pc.setTenBaiTap(rs.getString("tenBaiTap"));
                list.add(pc);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static List<PhanCong> timKiemPhanCong(String hoTen, Integer soNgay) {
        List<PhanCong> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
            "SELECT pc.*, sv.hoTen, bt.tenBaiTap " +
            "FROM PhanCong pc " +
            "JOIN SinhVien sv ON pc.maSV = sv.maSV " +
            "JOIN BaiTapNhom bt ON pc.maBaiTap = bt.maBaiTap WHERE 1=1"
        );

        if (hoTen != null && !hoTen.isEmpty()) {
            sql.append(" AND sv.hoTen LIKE ?");
        }
        if (soNgay != null) {
            sql.append(" AND pc.soNgayThamGia = ?");
        }
        sql.append(" ORDER BY pc.maPhanCong");

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {
            int index = 1;
            if (hoTen != null && !hoTen.isEmpty()) {
                pstmt.setString(index++, "%" + hoTen + "%");
            }
            if (soNgay != null) {
                pstmt.setInt(index++, soNgay);
            }

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                PhanCong pc = new PhanCong();
                pc.setMaPhanCong(rs.getInt("maPhanCong"));
                pc.setMaSV(rs.getInt("maSV"));
                pc.setMaBaiTap(rs.getInt("maBaiTap"));
                pc.setSoNgayThamGia(rs.getInt("soNgayThamGia"));
                pc.setViTriCongViec(rs.getString("viTriCongViec"));
                pc.setTenSinhVien(rs.getString("hoTen"));
                pc.setTenBaiTap(rs.getString("tenBaiTap"));
                list.add(pc);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static List<PhanCong> timKiemPhanCongTheoComboBox(String tenBaiTap, String hoTenSV) {
        List<PhanCong> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
            "SELECT pc.*, sv.hoTen, bt.tenBaiTap " +
            "FROM PhanCong pc " +
            "JOIN SinhVien sv ON pc.maSV = sv.maSV " +
            "JOIN BaiTapNhom bt ON pc.maBaiTap = bt.maBaiTap WHERE 1=1"
        );

        if (tenBaiTap != null && !tenBaiTap.isEmpty() && !tenBaiTap.equals("Tất cả")) {
            sql.append(" AND bt.tenBaiTap = ?");
        }
        if (hoTenSV != null && !hoTenSV.isEmpty() && !hoTenSV.equals("Tất cả")) {
            sql.append(" AND sv.hoTen = ?");
        }
        sql.append(" ORDER BY pc.maPhanCong");

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {
            int index = 1;
            if (tenBaiTap != null && !tenBaiTap.isEmpty() && !tenBaiTap.equals("Tất cả")) {
                pstmt.setString(index++, tenBaiTap);
            }
            if (hoTenSV != null && !hoTenSV.isEmpty() && !hoTenSV.equals("Tất cả")) {
                pstmt.setString(index++, hoTenSV);
            }

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                PhanCong pc = new PhanCong();
                pc.setMaPhanCong(rs.getInt("maPhanCong"));
                pc.setMaSV(rs.getInt("maSV"));
                pc.setMaBaiTap(rs.getInt("maBaiTap"));
                pc.setSoNgayThamGia(rs.getInt("soNgayThamGia"));
                pc.setViTriCongViec(rs.getString("viTriCongViec"));
                pc.setTenSinhVien(rs.getString("hoTen"));
                pc.setTenBaiTap(rs.getString("tenBaiTap"));
                list.add(pc);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static boolean kiemTraPhanCongTonTai(int maSV, int maBaiTap, String viTriCongViec) {
        String sql = "SELECT COUNT(*) as count FROM PhanCong WHERE maSV = ? AND maBaiTap = ? AND viTriCongViec = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, maSV);
            pstmt.setInt(2, maBaiTap);
            pstmt.setString(3, viTriCongViec);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("count") > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}

