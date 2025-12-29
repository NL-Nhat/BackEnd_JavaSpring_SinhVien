package com.example.sinhvien.repository;

import com.example.sinhvien.entity.SinhVien;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SinhVienRepository extends JpaRepository<SinhVien, Integer> {

    @Query("SELECT S FROM SinhVien S " +
            "JOIN FETCH S.lop " +
            "JOIN FETCH S.khoa")
    List<SinhVien> findAllSinhVien();
}
