package com.example.sinhvien.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "Khoa")
@NoArgsConstructor
@AllArgsConstructor
public class Khoa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer maKhoa;
    @Column(name = "tenKhoa", nullable = false)
    private String tenKhoa;
}
