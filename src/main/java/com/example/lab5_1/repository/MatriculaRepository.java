package com.example.lab5_1.repository;

import com.example.lab5_1.entity.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface MatriculaRepository extends JpaRepository<Matricula, Integer>
{
    @Transactional
    @Modifying
    void deleteByEstudiante_Id(Integer id);
    @Transactional
    @Modifying
    void deleteByCurso_Id(Integer id);

    Integer countByEstudiante_Id(Integer id);

}

