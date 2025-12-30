package com.example.sinhvien.service;

import com.example.sinhvien.dto.SinhVienRequestDTO;
import com.example.sinhvien.dto.SinhVienResponseDTO;
import com.example.sinhvien.entity.Khoa;
import com.example.sinhvien.entity.Lop;
import com.example.sinhvien.entity.SinhVien;
import com.example.sinhvien.repository.KhoaRepository;
import com.example.sinhvien.repository.LopRepository;
import com.example.sinhvien.repository.SinhVienRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor // Tự tạo Constructor cho các biến 'final'
public class SinhVienService {

    private final SinhVienRepository sinhVienRepository;
    private final KhoaRepository khoaRepository;
    private final LopRepository lopRepository;

    public List<SinhVienResponseDTO> getAllSinhVien() {
        List<SinhVien> SinhViens = sinhVienRepository.findAllSinhVien();

        /* .stream() Chuyển đổi danh sách List<SinhVien> (đang ở dạng tĩnh) sang một dòng dữ liệu (stream)
         để có thể thực hiện các thao tác xử lý tuần tự.
         mục đích là để có thể đi qua từng phần tử trong danh sách
         mà không cần quản lý chỉ số i như vòng lặp for.

        .map(sv -> ...) map nhận vào mỗi đối tượng sv (kiểu SinhVien)
        và biến đổi nó thành một đối tượng mới (kiểu SinhVienResponseDTO)
         */
        return SinhViens.stream().map(sv -> new SinhVienResponseDTO(
                sv.getMaSV(),
                sv.getTenSV(),
                sv.getDiaChi(),
                sv.getLop().getTenLop(),
                sv.getKhoa().getTenKhoa(),
                sv.getGioiTinh() == 1 ? "Nam" : (sv.getGioiTinh() == 2 ? "Nữ" : "Khác")
        )).collect(Collectors.toList());
        /* .collect(Collectors.toList()) Hàm này sẽ "gom" tất cả các DTO đó lại và đóng gói
         chúng vào một danh sách mới kiểu List<SinhVienResponseDTO> */
    }

    @Transactional
    public void createSinhVien(SinhVienRequestDTO sinhVienRequestDTO) {
        SinhVien sv = new SinhVien();
        Lop lop = lopRepository.findById(sinhVienRequestDTO.getLop())
                                .orElseThrow(() -> new RuntimeException("Không tìm thấy lớp học"));;
        Khoa khoa = khoaRepository.findById(sinhVienRequestDTO.getKhoa())
                                    .orElseThrow(() -> new RuntimeException("Không tìm thấy khoa"));

        sv.setKhoa(khoa);
        sv.setLop(lop);
        sv.setDiaChi(sinhVienRequestDTO.getDiaChi());

        Integer gioiTinh = sinhVienRequestDTO.getGioiTinh().equals("Nam") ? 1 : (sinhVienRequestDTO.getGioiTinh().equals("Nữ") ? 2 : 0);
        sv.setGioiTinh(gioiTinh);
        sv.setTenSV(sinhVienRequestDTO.getTenSV());

        sinhVienRepository.save(sv);
    }

    public void editSinhVien(Integer maSV, SinhVienRequestDTO sinhVienRequestDTO) {
        SinhVien sv = sinhVienRepository.findById(maSV).orElseThrow(() -> new RuntimeException("Khong tim thay sinh vien voi ID nay"));

        sv.setTenSV(sinhVienRequestDTO.getTenSV());
        sv.setDiaChi(sinhVienRequestDTO.getDiaChi());
        sv.setGioiTinh(sinhVienRequestDTO.getGioiTinh().equals("Nam") ? 1 : (sinhVienRequestDTO.getGioiTinh().equals("Nữ") ? 2 : 0));

        Lop lop = lopRepository.findById(sinhVienRequestDTO.getLop())
                                .orElseThrow(() -> new RuntimeException("Khong tim thay lop voi ID nay"));
        Khoa khoa = khoaRepository.findById(sinhVienRequestDTO.getKhoa())
                                .orElseThrow(() -> new RuntimeException("Khong tim thay khoa voi ID nay"));
        sv.setLop(lop);
        sv.setKhoa(khoa);

        sinhVienRepository.save(sv);
    }

    public SinhVienResponseDTO detailSinhVien(Integer maSV) {
        SinhVienResponseDTO sinhVienResponseDTO = new SinhVienResponseDTO();
        SinhVien sv = sinhVienRepository.findById(maSV).orElseThrow(() -> new RuntimeException("Khong tim thay sinh vien voi ID nay"));
        sinhVienResponseDTO.setMaSV(sv.getMaSV());
        sinhVienResponseDTO.setTenSV(sv.getTenSV());
        sinhVienResponseDTO.setTenLop(sv.getLop().getTenLop());
        sinhVienResponseDTO.setTenKhoa(sv.getKhoa().getTenKhoa());
        sinhVienResponseDTO.setDiaChi(sv.getDiaChi());
        sinhVienResponseDTO.setGioiTinh(sv.getGioiTinh() == 1 ? "Nam" : (sv.getGioiTinh() == 2 ? "Nữ" : "Khác"));

        return sinhVienResponseDTO;
    }

    @Transactional
    public void deleteSinhVien(Integer maSV) {
        if(!sinhVienRepository.existsById(maSV))
            throw new RuntimeException("Khong tim thay sinh vien voi ID nay");

        sinhVienRepository.deleteById(maSV);
    }
}
