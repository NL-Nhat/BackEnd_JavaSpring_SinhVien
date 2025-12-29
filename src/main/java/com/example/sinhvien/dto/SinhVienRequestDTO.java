package com.example.sinhvien.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SinhVienRequestDTO {

    private String tenSV;
    private String diaChi;
    private String gioiTinh;
    private Integer lop;
    private Integer khoa;
}
