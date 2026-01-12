package com.citasmedicas.agendamiento.controller;

import com.citasmedicas.agendamiento.entity.Usuario;
import com.citasmedicas.agendamiento.repository.UsuarioRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.beans.factory.annotation.Autowired;

@Controller
public class DashboardController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/dashboard")
    public String mostrarDashboard(Model model) {
        // Ahora estos métodos existen en el repository
        model.addAttribute("usuarios", usuarioRepository.obtenerTodos());
        model.addAttribute("totalUsuarios", usuarioRepository.obtenerTodos().size());
        model.addAttribute("medicosCount", usuarioRepository.contarPorRol(Usuario.Rol.MEDICO));
        model.addAttribute("pacientesCount", usuarioRepository.contarPorRol(Usuario.Rol.PACIENTE));
        model.addAttribute("administradoresCount", usuarioRepository.contarPorRol(Usuario.Rol.ADMINISTRADOR));

        return "dashboard";
    }
}