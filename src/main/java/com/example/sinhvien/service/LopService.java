package com.example.sinhvien.service;

import com.example.sinhvien.dto.LopRequestDTO;
import com.example.sinhvien.entity.Lop;
import com.example.sinhvien.repository.LopRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LopService {

    private final LopRepository lopRepository;

    public void createLop(LopRequestDTO lopRequestDTO) {
        Lop lop = new Lop();
        lop.setTenLop(lopRequestDTO.getTenLop());

        lopRepository.save(lop);
    }

}
