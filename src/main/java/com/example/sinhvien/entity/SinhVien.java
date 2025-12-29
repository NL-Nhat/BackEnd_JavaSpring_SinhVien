package com.example.sinhvien.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "SinhVien")
public class SinhVien {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer maSV;

    @Column(name = "tenSV", nullable = false)
    private  String tenSV;

    @Column(name = "gioiTinh", columnDefinition = "TINYINT UNSIGNED DEFAULT 1")
    private Integer gioiTinh;

    @Column(name = "diaChi")
    private String diaChi;

    @ManyToOne(fetch = FetchType.LAZY) //Dùng fetch = FetchType.LAZY (tải châm) để khi cần mới lấy, giúp tối ưu hiệu năng
    @JoinColumn(name = "idLop")
    private Lop lop;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idKhoa")
    private Khoa khoa;
}
