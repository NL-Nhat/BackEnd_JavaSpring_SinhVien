use sinhvien;

create table Lop (
	maLop int auto_increment not null primary key,
    tenLop nvarchar(100) not null
);

create table Khoa(
	maKhoa int auto_increment not null primary key,
    tenKhoa nvarchar(100) not null
);

create table SinhVien (
	maSV int auto_increment not null primary key,
    tenSV nvarchar(100) not null,
    gioiTinh TINYINT UNSIGNED DEFAULT 1 COMMENT '0: Unknown, 1: Male, 2: Female, 3: Other',
    -- UNSIGNED (không âm)
    diaChi nvarchar(255),
    idLop int not null ,
    idKhoa int not null,
	foreign key (idLop) references Lop(maLop),
    foreign key (idKhoa) references Khoa(maKhoa)
);

create table LopHocPhan (
	maLHP int auto_increment not null primary key,
    tenLHP nvarchar(100) not null
);

create table SinhVien_LopHP(
	maSVLHP int auto_increment not null primary key,
	maSV int not null,
    maLHP int not null,
    foreign key (maSV) references SinhVien(maSV),
    foreign key (maLHP) references LopHocPhan(maLHP),
    unique (maSV, maLHP),
    diem decimal(4,2)
);

select *from SinhVien;


