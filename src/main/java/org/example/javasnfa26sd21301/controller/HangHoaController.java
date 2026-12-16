package org.example.javasnfa26sd21301.controller;

import jakarta.validation.Valid;
import org.example.javasnfa26sd21301.entity.HangHoa;
import org.example.javasnfa26sd21301.service.HangHoaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hang-hoa")
public class HangHoaController {

    private final HangHoaService hangHoaService;

    public HangHoaController(HangHoaService hangHoaService) {
        this.hangHoaService = hangHoaService;
    }

    @GetMapping
    public List<HangHoa> danhSach(@RequestParam(required = false) String ten) {
        if (ten != null && !ten.isBlank()) {
            return hangHoaService.timTheoTen(ten);
        }
        return hangHoaService.layTatCa();
    }

    @GetMapping("/{id}")
    public ResponseEntity<HangHoa> chiTiet(@PathVariable Long id) {
        return hangHoaService.timTheoId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<HangHoa> themMoi(@Valid @RequestBody HangHoa hangHoa) {
        // Luôn tạo mới: bỏ id client gửi lên để save() không ghi đè bản ghi đã có
        hangHoa.setId(null);
        HangHoa saved = hangHoaService.luu(hangHoa);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HangHoa> capNhat(@PathVariable Long id, @Valid @RequestBody HangHoa hangHoa) {
        return hangHoaService.capNhat(id, hangHoa)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> xoa(@PathVariable Long id) {
        if (!hangHoaService.xoa(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}