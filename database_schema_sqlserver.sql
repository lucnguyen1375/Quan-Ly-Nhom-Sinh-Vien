-- Script tạo CSDL cho hệ thống Quản lý Nhóm Sinh viên
-- Database: SQL Server
-- Database name: quan_ly_nhom_sinh_vien

-- Tạo database (chạy riêng nếu cần)
-- CREATE DATABASE quan_ly_nhom_sinh_vien;
-- GO
-- USE quan_ly_nhom_sinh_vien;
-- GO

-- Xóa các bảng cũ nếu tồn tại (để reset)
IF EXISTS (SELECT * FROM sys.tables WHERE name = 'PhanCong')
    DROP TABLE PhanCong;
GO

IF EXISTS (SELECT * FROM sys.tables WHERE name = 'SinhVien')
    DROP TABLE SinhVien;
GO

IF EXISTS (SELECT * FROM sys.tables WHERE name = 'BaiTapNhom')
    DROP TABLE BaiTapNhom;
GO

-- Tạo bảng BaiTapNhom
CREATE TABLE BaiTapNhom (
    maBaiTap INT PRIMARY KEY IDENTITY(100,1),
    tenBaiTap NVARCHAR(255) NOT NULL,
    kieuBaiTap NVARCHAR(50) NOT NULL,
    tongThoiGian INT NOT NULL
);
GO

-- Tạo bảng SinhVien
CREATE TABLE SinhVien (
    maSV INT PRIMARY KEY IDENTITY(10000,1),
    hoTen NVARCHAR(255) NOT NULL,
    dienThoai NVARCHAR(20) NOT NULL,
    lop NVARCHAR(50) NOT NULL
);
GO

-- Tạo bảng PhanCong
CREATE TABLE PhanCong (
    maPhanCong INT PRIMARY KEY IDENTITY(1,1),
    maSV INT NOT NULL,
    maBaiTap INT NOT NULL,
    soNgayThamGia INT NOT NULL,
    viTriCongViec NVARCHAR(255) NOT NULL,
    FOREIGN KEY(maSV) REFERENCES SinhVien(maSV),
    FOREIGN KEY(maBaiTap) REFERENCES BaiTapNhom(maBaiTap),
    CONSTRAINT UQ_PhanCong UNIQUE(maSV, maBaiTap, viTriCongViec)
);
GO

-- Dữ liệu mẫu cho BaiTapNhom
INSERT INTO BaiTapNhom (tenBaiTap, kieuBaiTap, tongThoiGian) VALUES
    (N'Xây dựng website bán hàng', N'BT lớn', 60),
    (N'Phân tích thiết kế hệ thống', N'BT chuyên đề', 90),
    (N'Lập trình Java cơ bản', N'BT nhỏ', 30),
    (N'Thiết kế cơ sở dữ liệu', N'BT lớn', 45),
    (N'Nghiên cứu AI và Machine Learning', N'BT chuyên đề', 120);
GO

-- Dữ liệu mẫu cho SinhVien
INSERT INTO SinhVien (hoTen, dienThoai, lop) VALUES
    (N'Nguyễn Văn An', '0123456789', N'D21CQCN01-B'),
    (N'Trần Thị Bình', '0987654321', N'D21CQCN02-B'),
    (N'Lê Văn Cường', '0912345678', N'D21CQCN01-B'),
    (N'Phạm Thị Dung', '0898765432', N'D21CQCN03-B'),
    (N'Hoàng Văn Em', '0934567890', N'D21CQCN02-B'),
    (N'Võ Thị Phương', '0945678901', N'D21CQCN01-B'),
    (N'Đỗ Văn Giang', '0956789012', N'D21CQCN03-B'),
    (N'Bùi Thị Hương', '0967890123', N'D21CQCN02-B');
GO

-- Dữ liệu mẫu cho PhanCong
INSERT INTO PhanCong (maSV, maBaiTap, soNgayThamGia, viTriCongViec) VALUES
    (10000, 100, 50, N'Trưởng nhóm'),
    (10000, 100, 30, N'Lập trình Backend'),
    (10001, 100, 40, N'Thiết kế giao diện'),
    (10002, 101, 80, N'Trưởng nhóm'),
    (10003, 101, 60, N'Phân tích yêu cầu'),
    (10004, 102, 25, N'Lập trình'),
    (10005, 103, 35, N'Thiết kế Database'),
    (10006, 104, 90, N'Nghiên cứu thuật toán'),
    (10007, 104, 70, N'Xử lý dữ liệu');
GO

-- Truy vấn kiểm tra dữ liệu
SELECT * FROM BaiTapNhom;
GO

SELECT * FROM SinhVien;
GO

SELECT * FROM PhanCong;
GO

-- Truy vấn thông tin chi tiết phân công
SELECT
    pc.maPhanCong,
    sv.maSV,
    sv.hoTen,
    bt.maBaiTap,
    bt.tenBaiTap,
    pc.soNgayThamGia,
    bt.tongThoiGian,
    pc.viTriCongViec
FROM PhanCong pc
JOIN SinhVien sv ON pc.maSV = sv.maSV
JOIN BaiTapNhom bt ON pc.maBaiTap = bt.maBaiTap
ORDER BY pc.maPhanCong;
GO

-- Truy vấn thống kê
-- Số lượng phân công theo bài tập
SELECT
    bt.tenBaiTap,
    COUNT(pc.maPhanCong) as SoLuongPhanCong,
    AVG(pc.soNgayThamGia) as TrungBinhSoNgay
FROM BaiTapNhom bt
LEFT JOIN PhanCong pc ON bt.maBaiTap = pc.maBaiTap
GROUP BY bt.tenBaiTap;
GO

-- Sinh viên tham gia nhiều bài tập nhất
SELECT TOP 5
    sv.maSV,
    sv.hoTen,
    COUNT(pc.maBaiTap) as SoBaiTap,
    SUM(pc.soNgayThamGia) as TongSoNgay
FROM SinhVien sv
LEFT JOIN PhanCong pc ON sv.maSV = pc.maSV
GROUP BY sv.maSV, sv.hoTen
ORDER BY SoBaiTap DESC, TongSoNgay DESC;
GO

