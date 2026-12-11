package com.tarea4.tarea4.services;

import com.tarea4.tarea4.models.Registro;
import com.tarea4.tarea4.models.RegistroRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RegistroService{
    private final RegistroRepository registroRepository;
    public RegistroService(RegistroRepository registroRepository){
        this.registroRepository = registroRepository;
    }

    @Transactional(readOnly = true)
    public List<Registro> obtenerTodos(){
        return registroRepository.buscarTodosRegistros();
    }

    @Transactional
    public Registro eliminar(Integer id){
        Registro registro = registroRepository.findById(id).orElseThrow(() ->
            new IllegalArgumentException("No existe este registro"));
        registro.setEliminada(true);
        return registroRepository.save(registro);
    }

    @Transactional(readOnly = true)
    public long contarVigentes(){
        return registroRepository.countByEliminadaFalse();
    }
    
    @Transactional(readOnly = true)
    public long contarEliminados(){
        return registroRepository.countByEliminadaTrue();
    }
}