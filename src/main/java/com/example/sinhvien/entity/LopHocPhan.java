package com.example.sinhvien.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "LopHocPhan")
@NoArgsConstructor
@AllArgsConstructor
public class LopHocPhan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer maLHP;
    @Column(name = "tenLHP", nullable = false)
    private String tenLHP;
}
