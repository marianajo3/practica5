package com.example.lab5_1.controller;

import com.example.lab5_1.entity.Curso;
import com.example.lab5_1.entity.Estudiante;
import com.example.lab5_1.repository.CursoRepository;
import com.example.lab5_1.repository.EstudianteRepository;
import com.example.lab5_1.repository.MatriculaRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CursoController {
    @Autowired
    private MatriculaRepository matriculaRepository;
    @Autowired
    private CursoRepository cursoRepository;
    @Autowired
    private EstudianteRepository estudianteRepository;
    @GetMapping("/cursos/lista")
    public String listarCursoss(Model model) {
        model.addAttribute("cursos", cursoRepository.findAll());
        return "cursos/lista";
    }

    @GetMapping("/cursos/nuevo")
    public String nuevoCurso(Model model) {
        model.addAttribute("curso", new Curso());
        return "cursos/formulario";
    }

    @PostMapping("/cursos/guardar")
    public String guardarCurso(@Valid @ModelAttribute Curso curso, BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "cursos/formulario";
        }
        cursoRepository.save(curso);
        redirectAttributes.addFlashAttribute(
                "mensaje",
                "Curso guardado correctamente");
        return "redirect:/cursos/lista";
    }

    @GetMapping("/cursos/editar/{id}")
    public String editarCurso(@PathVariable Integer id, Model model) {
        Curso curso=cursoRepository.findById(id).orElse(null);
        model.addAttribute("curso",curso);
        return  "cursos/formulario";
    }
    @GetMapping("/cursos/eliminar/{id}")
    public String eliminarCursos(@PathVariable Integer id, Model model, RedirectAttributes redirectAttributes) {
        matriculaRepository.deleteByCurso_Id(id);
        cursoRepository.deleteById(id);

        redirectAttributes.addFlashAttribute(
                "mensaje",
                "Curso eliminado correctamente");
        return "redirect:/cursos/lista";
    }
}
