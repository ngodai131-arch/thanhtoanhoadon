package org.example.javasnfa26sd21301.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

@Entity
@Table(name = "HangHoa")
public class HangHoa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên hàng hóa không được để trống")
    @Column(nullable = false)
    private String ten;

    private String donViTinh;

    @NotNull(message = "Giá không được để trống")
    @PositiveOrZero(message = "Giá không được âm")
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal gia;

    @Min(value = 0, message = "Thuế suất từ 0 đến 100")
    @Max(value = 100, message = "Thuế suất từ 0 đến 100")
    private Integer thueSuat;

    public HangHoa() {
    }

    public HangHoa(Long id, String ten, String donViTinh, BigDecimal gia, Integer thueSuat) {
        this.id = id;
        this.ten = ten;
        this.donViTinh = donViTinh;
        this.gia = gia;
        this.thueSuat = thueSuat;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getDonViTinh() {
        return donViTinh;
    }

    public void setDonViTinh(String donViTinh) {
        this.donViTinh = donViTinh;
    }

    public BigDecimal getGia() {
        return gia;
    }

    public void setGia(BigDecimal gia) {
        this.gia = gia;
    }

    public Integer getThueSuat() {
        return thueSuat;
    }

    public void setThueSuat(Integer thueSuat) {
        this.thueSuat = thueSuat;
    }

    @Override
    public String toString() {
        return "HangHoa{" +
                "id=" + id +
                ", ten='" + ten + '\'' +
                ", donViTinh='" + donViTinh + '\'' +
                ", gia=" + gia +
                ", thueSuat=" + thueSuat +
                '}';
    }
}