package com.tiendastreaming.controlador;

import com.tiendastreaming.ServicioRepositorio;
import com.tiendastreaming.modelo.Servicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ServicioControlador {

    @Autowired
    private ServicioRepositorio servicioRepositorio;

    @GetMapping("/")
    public String inicio() {
        return "index";
    }

    @GetMapping("/registrar")
    public String mostrarFormulario(Model model) {
        model.addAttribute("servicio", new Servicio());
        return "registrar";
    }

    @PostMapping("/registrar")
    public String registrarServicio(@ModelAttribute Servicio servicio) {
        servicioRepositorio.guardar(servicio);
        return "redirect:/listar";
    }

    @GetMapping("/listar")
    public String listarServicios(Model model) {
        model.addAttribute("servicios", servicioRepositorio.obtenerTodos());
        return "listar";
    }
}