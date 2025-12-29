package com.example.sinhvien.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor //tạo Constructor chứa đủ tham số
public class SinhVienResponseDTO {

    private Integer maSV;
    private String tenSV;
    private String gioiTinh; //Trả về kiểu Nam, Nữ,...
    private String diaChi;
    private String tenKhoa;
    private String tenLop;
}
