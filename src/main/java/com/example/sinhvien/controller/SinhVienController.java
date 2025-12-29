package com.example.sinhvien.controller;

import com.example.sinhvien.dto.SinhVienRequestDTO;
import com.example.sinhvien.dto.SinhVienResponseDTO;
import com.example.sinhvien.service.SinhVienService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sinhvien")
@RequiredArgsConstructor // Tự tạo Constructor cho các biến 'final'
public class SinhVienController {

    //@Autowired Gán cái này thì không cần tạo new SinhVienService() hoặc dùng final (chuẩn)
    private final SinhVienService sinhVienService;

    @GetMapping("/all")
    public ResponseEntity<List<SinhVienResponseDTO>> getAllSinhVien() {
        List<SinhVienResponseDTO> listSV = sinhVienService.getAllSinhVien();
        return ResponseEntity.ok(listSV);
    }

    @PostMapping("/create")
    public ResponseEntity<?> createSinhVien(@RequestBody SinhVienRequestDTO sinhVienRequestDTO) {
        sinhVienService.createSinhVien(sinhVienRequestDTO);
        return ResponseEntity.ok("Tạo sinh viên thành công!");
    }
}
