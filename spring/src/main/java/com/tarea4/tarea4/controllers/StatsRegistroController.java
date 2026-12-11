package com.tarea4.tarea4.controllers;

import com.tarea4.tarea4.services.RegistroService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StatsRegistroController{
    private final RegistroService registroService;
    public StatsRegistroController(RegistroService registroService){
        this.registroService = registroService;
    }

    @GetMapping("/estadisticas-registros")
    public String mostrarStats(Model model){
        model.addAttribute("vigentes", registroService.contarVigentes());
        model.addAttribute("eliminados", registroService.contarEliminados());
        return "estadisticas-registros";
    }
}