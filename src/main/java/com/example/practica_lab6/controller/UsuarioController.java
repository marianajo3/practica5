package com.example.practica_lab6.controller;

import com.example.practica_lab6.dto.UsuarioDto;
import com.example.practica_lab6.entity.Usuario;
import com.example.practica_lab6.repository.MascotaRepository;
import com.example.practica_lab6.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@Controller
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;
    private MascotaController mascotaController;
    @Autowired
    private MascotaRepository mascotaRepository;

    @GetMapping("/usuarios/nuevo")
    public String nuevoUsuario(Model model) {
        model.addAttribute("usuario", new Usuario()); // 🔥 ESTO ES CLAVE
        return "usuarios/formulario";
    }

    /*
    👉 Model → backend ➜ frontend
    👉 @ModelAttribute → frontend ➜ backend
     */
    @PostMapping("/usuarios/guardar")
        public String guardarUsuario(@Valid @ModelAttribute Usuario usuario, BindingResult result, RedirectAttributes redirectAttributes){

        if (result.hasErrors()) {
            return "usuarios/formulario";
        }
        usuarioRepository.save(usuario);
        redirectAttributes.addFlashAttribute(
                "mensaje",
                "Usuario guardado correctamente");
            return "redirect:/usuarios/lista";


    }
    @GetMapping("/usuarios/lista")
    public String listarUsuarios(@RequestParam(required = false) String buscar,
                                 @RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "nombre") String sort,
                                 Model model) {
        //listar usuarios
        List<Usuario> usuarios;


        //busqueda
        if (buscar != null && !buscar.isBlank()) {
            usuarios = usuarioRepository.buscarPorNombreOCorreo(buscar);
        } else {
            usuarios = usuarioRepository.findAll();
        }
        //ORDENAR

        if (sort.equals("correo")) {
            usuarios.sort((a, b) -> a.getCorreo().compareToIgnoreCase(b.getCorreo()));
        } else {
            usuarios.sort((a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre()));
        }
        //dto para conteo mascotas
        List<UsuarioDto> usuariosDto = usuarios.stream()
                .map(u -> new UsuarioDto(
                        u.getId(),
                        u.getNombre(),
                        u.getCorreo(),
                        mascotaRepository.countByUsuario_Id(u.getId())
                ))
                .toList();

        //paginacion
        int pageSize = 5;
        int totalUsuarios = usuariosDto.size();
        int totalPages = (int) Math.ceil((double) totalUsuarios / pageSize);

        int start = page * pageSize;
        int end = Math.min(start + pageSize, totalUsuarios);

        //colocar una cierta cantidad por pagina
        List<UsuarioDto> usuariosPaginados;

        if (start >= totalUsuarios) {
            usuariosPaginados = List.of();
        } else {
            usuariosPaginados = usuariosDto.subList(start, end);
        }

        model.addAttribute("usuarios", usuariosPaginados);
        model.addAttribute("buscar", buscar);
        model.addAttribute("page", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("sort", sort);

        return "usuarios/lista";
    }

    @GetMapping("/usuarios/editar/{id}")
    public String editarUsuario(@PathVariable Integer id, Model model){
        Usuario usuario = usuarioRepository.findById(id).orElse(null);
        model.addAttribute("usuario", usuario);
        return "usuarios/formulario";

    }

    @GetMapping("/usuarios/eliminar/{id}")
    public String eliminarUsuario(@PathVariable Integer id, Model model, RedirectAttributes redirectAttributes){
        mascotaRepository.deleteByUsuario_Id(id);
        usuarioRepository.deleteById(id);

        redirectAttributes.addFlashAttribute("mensaje","Usuario eliminado correctamente");

        return "redirect:/usuarios/lista";
    }

}
