package com.example.sinhvien.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "SinhVien_LopHP")
public class SinhVien_LopHP {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer maSVLHP;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "maSV")
    private SinhVien maSV;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "maLHP")
    private LopHocPhan maLHP;

    @Column(name = "diem", precision = 4, scale = 2)
    private BigDecimal diem;
}
