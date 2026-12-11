package com.tarea4.tarea4.controllers;

import com.tarea4.tarea4.models.Avistamiento;
import com.tarea4.tarea4.models.Nota;
import com.tarea4.tarea4.services.AvistamientoService;
import com.tarea4.tarea4.services.NotaService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;

@Controller
public class AvistamientoController{
    private final AvistamientoService avistamientoService;
    private final NotaService notaService;

    public AvistamientoController(AvistamientoService avistamientoService, NotaService notaService){
        this.avistamientoService = avistamientoService;
        this.notaService = notaService;
    }

    @GetMapping("/")
    public String inicio(){
        return "redirect:/buscador";
    }

    @GetMapping("/buscador")
    public String buscador(){
        return "buscador";
    }

    @GetMapping("/api/avistamientos/buscar")
    @ResponseBody
    @Transactional(readOnly = true)
    public List<AvistamientoResultado> buscar(@RequestParam(defaultValue = "") String texto){
        return avistamientoService.buscar(texto).stream().map(this::convertirResultado).toList();
    }

    @PostMapping("/api/avistamientos/{id}/notas")
    @ResponseBody
    public ResponseEntity<?> agregarNota(@PathVariable Integer id, @Valid @RequestBody NotaRequest solicitud){
        try{
            Nota nota = notaService.agregarNota(id, solicitud.nota());
            double promedio = notaService.calcularPromedio(id);
            return ResponseEntity.ok(
                new NotaResultado(nota.getNota(), promedio)
            );
        } catch (IllegalArgumentException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    private AvistamientoResultado convertirResultado(Avistamiento a){
        String voluntario = a.getVoluntario() != null
            ? a.getVoluntario().getNombre()
            : "Sin voluntario";

        String ave = a.getAve() != null
            ? a.getAve().getNombre()
            : "Sin ave";

        String comuna = a.getVoluntario() != null
            && a.getVoluntario().getComuna() != null
            ? a.getVoluntario().getComuna().getNombre()
            : "Sin comuna";

        return new AvistamientoResultado(
            a.getId(),
            voluntario,
            a.getFechaHora(),
            ave,
            comuna,
            notaService.calcularPromedio(a.getId()),
            notaService.tieneNotas(a.getId())
        );
    }

    public record AvistamientoResultado(
        Integer id,
        String voluntario,
        LocalDateTime fechaHora,
        String ave,
        String comuna,
        double promedio,
        boolean evaluado
    ){}

    public record NotaRequest(
        @Min(1) @Max(7) Integer nota
    ){}

    public record NotaResultado(Integer nota, double promedio){}
}