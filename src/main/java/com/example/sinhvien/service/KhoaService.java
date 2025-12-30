package com.example.sinhvien.service;

import com.example.sinhvien.dto.KhoaRequestDTO;
import com.example.sinhvien.entity.Khoa;
import com.example.sinhvien.repository.KhoaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KhoaService {

    private final KhoaRepository khoaRepository;

    public void createKhoa(KhoaRequestDTO khoaRequestDTO) {
        Khoa khoa = new Khoa();
        khoa.setTenKhoa(khoaRequestDTO.getTenKhoa());

        khoaRepository.save(khoa);
    }
}
