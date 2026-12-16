package org.example.javasnfa26sd21301.service;

import org.example.javasnfa26sd21301.entity.HangHoa;
import org.example.javasnfa26sd21301.repository.HangHoaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class HangHoaService {

    private final HangHoaRepository hangHoaRepository;

    public HangHoaService(HangHoaRepository hangHoaRepository) {
        this.hangHoaRepository = hangHoaRepository;
    }

    @Transactional(readOnly = true)
    public List<HangHoa> layTatCa() {
        return hangHoaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<HangHoa> timTheoId(Long id) {
        return hangHoaRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<HangHoa> timTheoTen(String ten) {
        return hangHoaRepository.findByTenContainingIgnoreCase(ten);
    }

    @Transactional
    public HangHoa luu(HangHoa hangHoa) {
        return hangHoaRepository.save(hangHoa);
    }

    @Transactional
    public Optional<HangHoa> capNhat(Long id, HangHoa thongTinMoi) {
        return hangHoaRepository.findById(id).map(hh -> {
            hh.setTen(thongTinMoi.getTen());
            hh.setDonViTinh(thongTinMoi.getDonViTinh());
            hh.setGia(thongTinMoi.getGia());
            hh.setThueSuat(thongTinMoi.getThueSuat());
            return hangHoaRepository.save(hh);
        });
    }

    @Transactional
    public boolean xoa(Long id) {
        if (!hangHoaRepository.existsById(id)) {
            return false;
        }
        hangHoaRepository.deleteById(id);
        return true;
    }
}