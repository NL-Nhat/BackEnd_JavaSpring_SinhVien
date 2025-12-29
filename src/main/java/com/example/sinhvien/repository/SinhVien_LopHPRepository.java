package com.example.sinhvien.repository;

import com.example.sinhvien.entity.SinhVien_LopHP;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SinhVien_LopHPRepository extends JpaRepository<SinhVien_LopHP, Integer> {
}
