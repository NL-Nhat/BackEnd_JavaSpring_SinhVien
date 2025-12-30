package com.example.sinhvien.customexception;

import com.example.sinhvien.dto.ErrorResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
/* Thay vì bạn phải viết hàng chục khối try-catch trong từng Controller,
chỉ cần viết logic xử lý lỗi tại một nơi duy nhất.

Đây là một Annotation kết hợp giữa @ControllerAdvice và @ResponseBody

Khi có một lỗi quăng ra (throw), nó sẽ được đưa về class này để xử lý
và trả về định dạng JSON thống nhất cho Client. */

public class GlobalExceptionHandler {

    // Xử lý lỗi thiếu trường dữ liệu (FieldRequiredException bạn đã tạo)
    @ExceptionHandler(FieldRequiredException.class)
    public ResponseEntity<ErrorResponseDTO> handleFieldRequired(FieldRequiredException ex) {
        ErrorResponseDTO error = new ErrorResponseDTO();
        error.setMesage(ex.getMessage());
        error.setDetail(List.of("Vui lòng kiểm tra lại các trường bắt buộc"));

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    // Xử lý lỗi không tìm thấy tài nguyên (RuntimeException)
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntimeException(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }

    // Xử lý tất cả các lỗi hệ thống khác (Exception chung)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGeneralException(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Lỗi hệ thống: " + ex.getMessage());
    }
}
