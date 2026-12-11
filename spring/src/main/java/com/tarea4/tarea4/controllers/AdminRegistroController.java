package com.tarea4.tarea4.controllers;

import com.tarea4.tarea4.models.Registro;
import com.tarea4.tarea4.models.Log;
import com.tarea4.tarea4.services.LogService;
import com.tarea4.tarea4.services.RegistroService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.transaction.annotation.Transactional;

@Controller
public class AdminRegistroController{
    private final RegistroService registroService;
    private final LogService logService;
    public AdminRegistroController(RegistroService registroService, LogService logService){
        this.registroService = registroService;
        this.logService = logService;
    }

    @GetMapping("/admin-registros")
    public String mostrarRegistros(Model model){
        model.addAttribute("registros", registroService.obtenerTodos());
        return "admin-registros";
    }

    @PostMapping("/admin-registros/{id}/eliminar")
    @Transactional
    public String eliminarRegistro(@PathVariable Integer id, @RequestParam String motivo, RedirectAttributes redirectAttributes){
        if(motivo.trim().length() < 5 || motivo.length() > 200){
            redirectAttributes.addFlashAttribute("error", "El motivo debe tener entre 5 y 200 caracteres");
            return "redirect:/admin-registros";
        }

        Registro registro = registroService.eliminar(id);
        String mensaje = "eliminado registro" + registro.getId() + " por usuario admin, motivo: " + motivo;
        logService.guardar(mensaje);
        redirectAttributes.addFlashAttribute("exito", "El registro fue eliminado correctamente");
        
        return "redirect:/admin-registros";
    }
}