package com.example.lab5_1.controller;

import com.example.lab5_1.entity.Estudiante;
import com.example.lab5_1.entity.Matricula;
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
public class MatriculaController {
    @Autowired
    private MatriculaRepository matriculaRepository;
    @Autowired
    private CursoRepository cursoRepository;
    @Autowired
    private EstudianteRepository estudianteRepository;
    @GetMapping("/matriculas/lista")
    public String listarMatriculas(Model model) {
        model.addAttribute("matriculas", matriculaRepository.findAll());
        return "matriculas/lista";
    }

    @GetMapping("/matriculas/nuevo")
    public String nuevaMatricula(Model model) {
        model.addAttribute("matricula", new Matricula());
        model.addAttribute("estudiantes",estudianteRepository.findAll());
        model.addAttribute("cursos",cursoRepository.findAll());

        return "matriculas/formulario";
    }

    @PostMapping("/matriculas/guardar")
    public String guardarMatriculas(@Valid @ModelAttribute Matricula matricula, BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "matriculas/formulario";}

        matriculaRepository.save(matricula);
        redirectAttributes.addFlashAttribute(
                "mensaje",
                "Matricula guardada correctamente");
        return "redirect:/matriculas/lista";
    }

    @GetMapping("/matriculas/editar/{id}")
    public String editarMatricula(@PathVariable Integer id, Model model) {
        Matricula matricula=matriculaRepository.findById(id).orElse(null);
        model.addAttribute("matricula",matricula);
        model.addAttribute("estudiantes",estudianteRepository.findAll());
        model.addAttribute("cursos",cursoRepository.findAll());
        return  "matriculas/formulario";
    }
    @GetMapping("/matriculas/eliminar/{id}")
    public String eliminarMatriculas(@PathVariable Integer id, Model model, RedirectAttributes redirectAttributes) {

        matriculaRepository.deleteById(id);
        redirectAttributes.addFlashAttribute(
                "mensaje",
                "Matricula eliminada correctamente");
        return "redirect:/matriculas/lista";
    }

}
