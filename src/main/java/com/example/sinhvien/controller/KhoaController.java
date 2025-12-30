package com.example.sinhvien.controller;

import com.example.sinhvien.dto.KhoaRequestDTO;
import com.example.sinhvien.service.KhoaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/khoa")
public class KhoaController {

    private final KhoaService khoaService;

    @PostMapping("/create")
    public ResponseEntity<?> createKhoa(@RequestBody KhoaRequestDTO khoaRequestDTO) {
        khoaService.createKhoa(khoaRequestDTO);

        return ResponseEntity.ok("Tao khoa thanh cong");
    }
}
