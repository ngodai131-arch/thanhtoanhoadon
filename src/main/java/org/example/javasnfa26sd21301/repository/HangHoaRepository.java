package org.example.javasnfa26sd21301.repository;

import org.example.javasnfa26sd21301.entity.HangHoa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HangHoaRepository extends JpaRepository<HangHoa, Long> {
    List<HangHoa> findByTenContainingIgnoreCase(String ten);
}