package com.example.practica_lab6.repository;

import com.example.practica_lab6.entity.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface MascotaRepository extends JpaRepository<Mascota, Integer> {
    @Transactional
    @Modifying
    void deleteByUsuario_Id(Integer id);

    Integer countByUsuario_Id(Integer id);
}
