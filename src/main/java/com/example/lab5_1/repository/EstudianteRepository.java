package com.example.lab5_1.repository;

import com.example.lab5_1.entity.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EstudianteRepository extends JpaRepository<Estudiante,Integer> {
    @Query("""
    SELECT e FROM Estudiante e
    WHERE LOWER(e.nombre) LIKE LOWER(CONCAT('%', :texto, '%'))
       OR LOWER(e.correo) LIKE LOWER(CONCAT('%', :texto, '%'))
""")
    List<Estudiante> buscarPorNombreOCorreo(@Param("texto") String texto);
}
