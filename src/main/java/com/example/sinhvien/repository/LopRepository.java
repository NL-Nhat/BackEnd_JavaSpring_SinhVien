package com.example.sinhvien.repository;

import com.example.sinhvien.entity.Lop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LopRepository extends JpaRepository<Lop, Integer> {

}
