package com.tarea4.tarea4.services;

import com.tarea4.tarea4.models.Avistamiento;
import com.tarea4.tarea4.models.AvistamientoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AvistamientoService{
    private final AvistamientoRepository avistamientoRepository;

    public AvistamientoService(AvistamientoRepository avistamientoRepository){
        this.avistamientoRepository = avistamientoRepository;
    }

    public List<Avistamiento> buscar(String texto){
        if(texto == null || texto.isBlank()){
            return avistamientoRepository.findAllByOrderByFechaHoraDesc();
        }
        return avistamientoRepository.buscarPorTexto(texto.trim());
    }
    public Avistamiento buscarPorId(Integer id){
        return avistamientoRepository.findById(id).orElseThrow(() ->
            new IllegalArgumentException("No existe el avistamiento solicitado"));
    }
}