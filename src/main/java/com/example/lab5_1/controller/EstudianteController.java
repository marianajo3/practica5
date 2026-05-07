package com.example.lab5_1.controller;

import com.example.lab5_1.dto.EstudianteDto;
import com.example.lab5_1.entity.Estudiante;
import com.example.lab5_1.repository.CursoRepository;
import com.example.lab5_1.repository.EstudianteRepository;
import com.example.lab5_1.repository.MatriculaRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;
@Controller
public class EstudianteController {
    @Autowired
    private MatriculaRepository matriculaRepository;
    @Autowired
    private CursoRepository cursoRepository;
    @Autowired
    private EstudianteRepository estudianteRepository;
    @GetMapping("/estudiantes/lista")
    public String listarEstudiantes(@RequestParam(required = false) String buscar,
                                    @RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "nombre") String sort,
                                    Model model) {
        List<Estudiante> estudiantes;
        if (buscar != null && !buscar.isBlank()) {
            estudiantes = estudianteRepository.buscarPorNombreOCorreo(buscar);
        } else {
            estudiantes = estudianteRepository.findAll();
        }
        if (sort.equals("correo")) {
            estudiantes.sort((a, b) -> a.getCorreo().compareToIgnoreCase(b.getCorreo()));
        } else {
            estudiantes.sort((a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre()));
        }

        List<EstudianteDto> estudiantesDto = estudiantes.stream().map(e -> new EstudianteDto(e.getId(),e.getNombre(),e.getCorreo(), e.getCiclo(), matriculaRepository.countByEstudiante_Id(e.getId()))).toList();

        model.addAttribute("buscar", buscar);
        model.addAttribute("sort", sort);
        model.addAttribute("estudiantes", estudiantesDto);
        return "estudiantes/lista";
    }

    @GetMapping("/estudiantes/nuevo")
    public String nuevoEstudiante(Model model) {
        model.addAttribute("estudiante", new Estudiante());
        return "estudiantes/formulario";
    }

    @PostMapping("/estudiantes/guardar")
    public String guardarEstudiante(@Valid @ModelAttribute Estudiante estudiante, BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "estudiantes/formulario";
        }
        estudianteRepository.save(estudiante);
        redirectAttributes.addFlashAttribute(
                "mensaje",
                "Estudiante guardado correctamente");
        return "redirect:/estudiantes/lista";
    }

    @GetMapping("/estudiantes/editar/{id}")
    public String editarEstudiante(@PathVariable Integer id, Model model) {
        Estudiante estudiante=estudianteRepository.findById(id).orElse(null);
        model.addAttribute("estudiante",estudiante);

        return  "estudiantes/formulario";
    }
    @GetMapping("/estudiantes/eliminar/{id}")
    public String eliminarEstudiante(@PathVariable Integer id, Model model, RedirectAttributes redirectAttributes) {

        matriculaRepository.deleteByEstudiante_Id(id);
        estudianteRepository.deleteById(id);
        redirectAttributes.addFlashAttribute(
                "mensaje",
                "Estudiante eliminado correctamente");
        return "redirect:/estudiantes/lista";
    }
}
