-- Script tạo CSDL cho hệ thống Quản lý Nhóm Sinh viên
-- Database: SQLite

-- Tạo bảng BaiTapNhom
CREATE TABLE IF NOT EXISTS BaiTapNhom (
    maBaiTap INTEGER PRIMARY KEY AUTOINCREMENT,
    tenBaiTap TEXT NOT NULL,
    kieuBaiTap TEXT NOT NULL,
    tongThoiGian INTEGER NOT NULL
);

-- Tạo bảng SinhVien
CREATE TABLE IF NOT EXISTS SinhVien (
    maSV INTEGER PRIMARY KEY AUTOINCREMENT,
    hoTen TEXT NOT NULL,
    dienThoai TEXT NOT NULL,
    lop TEXT NOT NULL
);

-- Tạo bảng PhanCong
CREATE TABLE IF NOT EXISTS PhanCong (
    maPhanCong INTEGER PRIMARY KEY AUTOINCREMENT,
    maSV INTEGER NOT NULL,
    maBaiTap INTEGER NOT NULL,
    soNgayThamGia INTEGER NOT NULL,
    viTriCongViec TEXT NOT NULL,
    FOREIGN KEY(maSV) REFERENCES SinhVien(maSV),
    FOREIGN KEY(maBaiTap) REFERENCES BaiTapNhom(maBaiTap),
    UNIQUE(maSV, maBaiTap, viTriCongViec)
);

-- Thiết lập mã bài tập bắt đầu từ 100 (3 chữ số)
INSERT INTO sqlite_sequence (name, seq) VALUES ('BaiTapNhom', 99);

-- Thiết lập mã sinh viên bắt đầu từ 10000 (5 chữ số)
INSERT INTO sqlite_sequence (name, seq) VALUES ('SinhVien', 9999);

-- Dữ liệu mẫu cho BaiTapNhom
INSERT INTO BaiTapNhom (tenBaiTap, kieuBaiTap, tongThoiGian) VALUES
    ('Xây dựng website bán hàng', 'BT lớn', 60),
    ('Phân tích thiết kế hệ thống', 'BT chuyên đề', 90),
    ('Lập trình Java cơ bản', 'BT nhỏ', 30),
    ('Thiết kế cơ sở dữ liệu', 'BT lớn', 45),
    ('Nghiên cứu AI và Machine Learning', 'BT chuyên đề', 120);

-- Dữ liệu mẫu cho SinhVien
INSERT INTO SinhVien (hoTen, dienThoai, lop) VALUES
    ('Nguyễn Văn An', '0123456789', 'D21CQCN01-B'),
    ('Trần Thị Bình', '0987654321', 'D21CQCN02-B'),
    ('Lê Văn Cường', '0912345678', 'D21CQCN01-B'),
    ('Phạm Thị Dung', '0898765432', 'D21CQCN03-B'),
    ('Hoàng Văn Em', '0934567890', 'D21CQCN02-B'),
    ('Võ Thị Phương', '0945678901', 'D21CQCN01-B'),
    ('Đỗ Văn Giang', '0956789012', 'D21CQCN03-B'),
    ('Bùi Thị Hương', '0967890123', 'D21CQCN02-B');

-- Dữ liệu mẫu cho PhanCong
INSERT INTO PhanCong (maSV, maBaiTap, soNgayThamGia, viTriCongViec) VALUES
    (10000, 100, 50, 'Trưởng nhóm'),
    (10000, 100, 30, 'Lập trình Backend'),
    (10001, 100, 40, 'Thiết kế giao diện'),
    (10002, 101, 80, 'Trưởng nhóm'),
    (10003, 101, 60, 'Phân tích yêu cầu'),
    (10004, 102, 25, 'Lập trình'),
    (10005, 103, 35, 'Thiết kế Database'),
    (10006, 104, 90, 'Nghiên cứu thuật toán'),
    (10007, 104, 70, 'Xử lý dữ liệu');

-- Truy vấn kiểm tra dữ liệu
-- SELECT * FROM BaiTapNhom;
-- SELECT * FROM SinhVien;
-- SELECT * FROM PhanCong;

-- Truy vấn thông tin chi tiết phân công
-- SELECT
--     pc.maPhanCong,
--     sv.maSV,
--     sv.hoTen,
--     bt.maBaiTap,
--     bt.tenBaiTap,
--     pc.soNgayThamGia,
--     bt.tongThoiGian,
--     pc.viTriCongViec
-- FROM PhanCong pc
-- JOIN SinhVien sv ON pc.maSV = sv.maSV
-- JOIN BaiTapNhom bt ON pc.maBaiTap = bt.maBaiTap
-- ORDER BY pc.maPhanCong;

