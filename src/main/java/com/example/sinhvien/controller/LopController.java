package com.example.sinhvien.controller;

import com.example.sinhvien.dto.LopRequestDTO;
import com.example.sinhvien.service.LopService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/lop")
@RequiredArgsConstructor
public class LopController {

    private final LopService lopService;

    @PostMapping("/create")
    public ResponseEntity<?> createLop(@RequestBody LopRequestDTO lopRequestDTO) {
        lopService.createLop(lopRequestDTO);

        return ResponseEntity.ok("Tao lop thanh cong");
    }
}
