package com.tarea4.tarea4.controllers;

import com.tarea4.tarea4.services.LogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LogController{
    private final LogService logService;
    public LogController(LogService logService){
        this.logService = logService;
    }

    @GetMapping("/mensajes-log")
    public String mostrarLog(Model model){
        model.addAttribute("mensajes", logService.obtenerTodos());
        return "mensajes-log";
    }
}