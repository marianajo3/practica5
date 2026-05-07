package com.example.lab5_1.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class EstudianteDto {
    private Integer id;
    private String nombre;
    private String correo;
    private Integer ciclo;
    private Integer cantidadMatriculas;
}
