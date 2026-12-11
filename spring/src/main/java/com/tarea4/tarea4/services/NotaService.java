package com.tarea4.tarea4.services;

import com.tarea4.tarea4.models.Avistamiento;
import com.tarea4.tarea4.models.AvistamientoRepository;
import com.tarea4.tarea4.models.Nota;
import com.tarea4.tarea4.models.NotaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class NotaService{
    private final NotaRepository notaRepository;
    private final AvistamientoRepository avistamientoRepository;

    public NotaService(NotaRepository notaRepository, AvistamientoRepository avistamientoRepository) {
        this.notaRepository = notaRepository;
        this.avistamientoRepository = avistamientoRepository;
    }

    @Transactional
    public Nota agregarNota(Integer avistamientoId, Integer valor){
        if(valor == null || valor <1 || valor >7){
            throw new IllegalArgumentException("La nota debe estar en el rango entre 1 y 7");
        }
        Avistamiento avistamiento = avistamientoRepository.findById(avistamientoId).orElseThrow(()->
            new IllegalArgumentException("No existe este avistamiento"));

        Nota nota = new Nota();
        nota.setAvistamiento(avistamiento);
        nota.setNota(valor);

        return notaRepository.save(nota);
    }

    @Transactional(readOnly = true)
    public double calcularPromedio(Integer avistamientoId){
        List<Nota> notas = notaRepository.findByAvistamientoId(avistamientoId);
        return notas.stream().mapToInt(Nota::getNota).average().orElse(0.0);
    }

    @Transactional(readOnly = true)
    public boolean tieneNotas(Integer avistamientoId){
        return !notaRepository.findByAvistamientoId(avistamientoId).isEmpty();
    }
}
