package com.example.sinhvien.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Lop")
@Data
public class Lop {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer maLop;
    @Column(name = "tenLop", nullable = false) //Nếu tên ở đây và database khác nhau thì để @Column
    private String tenLop;
}
