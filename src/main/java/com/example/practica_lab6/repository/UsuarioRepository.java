package com.example.practica_lab6.repository;

import com.example.practica_lab6.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UsuarioRepository extends JpaRepository<Usuario,Integer> {

    @Query("""
    SELECT u FROM Usuario u
    WHERE LOWER(u.nombre) LIKE LOWER(CONCAT('%', :texto, '%'))
       OR LOWER(u.correo) LIKE LOWER(CONCAT('%', :texto, '%'))
""")
    List<Usuario> buscarPorNombreOCorreo(@Param("texto") String texto);
}
