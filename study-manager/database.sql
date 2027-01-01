CREATE DATABASE study_manager_db;
GO
USE study_manager_db;
GO

CREATE TABLE lich_hoc (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    ten_mon NVARCHAR(150) NOT NULL,
    giang_vien NVARCHAR(100),
    phong_hoc NVARCHAR(50),
    thu_trong_tuan INT NOT NULL, -- 2 (Thu 2) -> 8 (Chu nhat)
    gio_bat_dau TIME NOT NULL,
    gio_ket_thuc TIME NOT NULL
);

CREATE TABLE bai_tap (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    lich_hoc_id BIGINT NOT NULL,
    tieu_de NVARCHAR(200) NOT NULL,
    mo_ta NVARCHAR(500),
    han_nop DATETIME2 NOT NULL,
    hoan_thanh BIT NOT NULL DEFAULT 0,
    CONSTRAINT FK_BaiTap_LichHoc FOREIGN KEY (lich_hoc_id)
        REFERENCES lich_hoc(id) ON DELETE CASCADE
);
CREATE TABLE mon_hoc (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    ma VARCHAR(30) NULL,
    ten NVARCHAR(200) NOT NULL,
    hk INT NULL,
    tc INT NULL,
    loai NVARCHAR(50) NULL,
    dat BIT DEFAULT 0,
    gv NVARCHAR(150) NULL,
    email VARCHAR(150) NULL,
    sdt VARCHAR(30) NULL
);
-- Du lieu mau
INSERT INTO lich_hoc (ten_mon, giang_vien, phong_hoc, thu_trong_tuan, gio_bat_dau, gio_ket_thuc)
VALUES 
(N'Phát triển ứng dụng Web', N'ThS. Nguyễn Văn A', N'H5.2', 2, '07:00', '09:30'),
(N'Cơ sở dữ liệu SQL', N'TS. Trần Thị B', N'H4.1', 4, '13:00', '15:30');

INSERT INTO bai_tap (lich_hoc_id, tieu_de, mo_ta, han_nop, hoan_thanh)
VALUES 
(1, N'Thực hành React & Spring Boot', N'Nộp link GitHub bài quản lý học tập', DATEADD(HOUR, 18, GETDATE()), 0),
(2, N'Thiết kế ERD', N'Chuẩn hóa 3NF cho hệ thống', DATEADD(DAY, 2, GETDATE()), 0);
