package com.example.lab5_1.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "matriculas")
public class Matricula {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @NotNull
    private LocalDate fecha_matricula;
    @NotBlank
    private String estado;

    @ManyToOne
    @JoinColumn(name ="estudiante_id")
    private Estudiante estudiante;

    @ManyToOne
    @JoinColumn(name= "curso_id")
    private Curso curso;
}
