package com.example.sinhvien.controller;

import com.example.sinhvien.customexception.FieldRequiredException;
import com.example.sinhvien.dto.ErrorResponseDTO;
import com.example.sinhvien.dto.SinhVienRequestDTO;
import com.example.sinhvien.dto.SinhVienResponseDTO;
import com.example.sinhvien.service.SinhVienService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/sinhvien")
@RequiredArgsConstructor // Tự tạo Constructor cho các biến 'final'
public class SinhVienController {

    //@Autowired Gán cái này thì không cần tạo new SinhVienService() hoặc dùng final (chuẩn)
    private final SinhVienService sinhVienService;

    @GetMapping("/all")
    public ResponseEntity<?> getAllSinhVien() {
        List<SinhVienResponseDTO> listSV = sinhVienService.getAllSinhVien();

        if (listSV == null || listSV.isEmpty())
            return ResponseEntity.ok("Khong co sinh vien nao");
        return ResponseEntity.ok(listSV);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> detailSinhVien(@PathVariable("id") Integer maSV) {
        if(maSV == null || maSV <= 0){
            ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO();
            errorResponseDTO.setMesage("Ma sinh vien khong hop le");

            List<String> listErr = new ArrayList<>();
            listErr.add("Ma sin vien bi null hoac be hon 1");

            errorResponseDTO.setDetail(listErr);

            return ResponseEntity.badRequest().body(errorResponseDTO);
        }

        try {
            return ResponseEntity.ok(sinhVienService.detailSinhVien(maSV));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }

    }

    @PostMapping("/create")
    public ResponseEntity<?> createSinhVien(@RequestBody SinhVienRequestDTO sinhVienRequestDTO) {
        try {
            checkError(sinhVienRequestDTO);
        } catch (FieldRequiredException e) {
            ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO();
            errorResponseDTO.setMesage(e.getMessage());

            List<String> listErr = new ArrayList<>();
            listErr.add("Kiem tra tenSV, diaChi, Lop, Khoa");

            errorResponseDTO.setDetail(listErr);

            return ResponseEntity.badRequest().body(errorResponseDTO);
        }

        sinhVienService.createSinhVien(sinhVienRequestDTO);
        return ResponseEntity.ok("Tạo sinh viên thành công!");
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<?> editSinhVien(@PathVariable("id") Integer maSV,
                                          @RequestBody SinhVienRequestDTO sinhVienRequestDTO) {
        if(maSV == null || maSV <= 0) {
            ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO();
            errorResponseDTO.setMesage("Ma sinh vien khong hop le");

            List<String> listErr = new ArrayList<>();
            listErr.add("Ma sinh vien bi null hoac nho hon 1");
            errorResponseDTO.setDetail(listErr);

            return ResponseEntity.badRequest().body(errorResponseDTO);
        }

        // // Nếu có lỗi, nó sẽ tự throw và GlobalExceptionHandler sẽ bắt lấy
        checkError(sinhVienRequestDTO);

        // // Nếu không tìm thấy ID, Service throw lỗi, Handler sẽ bắt lấy
        sinhVienService.editSinhVien(maSV, sinhVienRequestDTO);

        return ResponseEntity.ok("Cap nhat sinh vien thanh cong");
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteSinhVien(@PathVariable("id") Integer maSV) {
        if(maSV == null || maSV <= 0){
            ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO();
            errorResponseDTO.setMesage("Ma sinh vien khong hop le");

            List<String> listErr = new ArrayList<>();
            listErr.add("Ma sinh vien bi null");
            listErr.add("Ma sinh vien khong duoc nho hon 1");

            errorResponseDTO.setDetail(listErr);

            return ResponseEntity.badRequest().body(errorResponseDTO);
        }

        try {
            sinhVienService.deleteSinhVien(maSV);
            return ResponseEntity.ok("Xoa sinh vien thanh cong");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    //Hàm tạo Exception kiểm tra lỗi
    public void checkError(SinhVienRequestDTO sinhVienRequestDTO) throws FieldRequiredException {
        if(sinhVienRequestDTO.getTenSV() == null || sinhVienRequestDTO.getTenSV().isEmpty())
            throw new FieldRequiredException("Ten bi null hoac rong");
        if(sinhVienRequestDTO.getLop() == null)
            throw new FieldRequiredException("Lop cua sinh vien bi null");
        if(sinhVienRequestDTO.getKhoa() == null)
            throw new FieldRequiredException("Khoa cua sinh vien bi null");
        if(sinhVienRequestDTO.getDiaChi().isEmpty())
            throw new FieldRequiredException("Dia chi cua sinh vien bi rong");
    }
}
