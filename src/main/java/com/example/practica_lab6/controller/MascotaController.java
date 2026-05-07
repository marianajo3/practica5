package com.example.practica_lab6.controller;

import com.example.practica_lab6.entity.Mascota;
import com.example.practica_lab6.repository.MascotaRepository;
import com.example.practica_lab6.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class MascotaController {
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private MascotaRepository mascotaRepository;

    @GetMapping("/mascotas/lista")
    public String listaMascotas(Model model) {
        model.addAttribute("mascotas", mascotaRepository.findAll());
        return "mascotas/lista";
    }

    @GetMapping("/mascotas/nuevo")
    public String nuevoMascota(Model model){
        model.addAttribute("mascota", new Mascota());
        model.addAttribute("usuarios",usuarioRepository.findAll());
        return "mascotas/formulario";
    }

    @PostMapping("/mascotas/guardar")
    public String guardarMascota(@ModelAttribute Mascota mascota, Model model){
        mascotaRepository.save(mascota);
        return "redirect:/mascotas/lista";
    }


}
