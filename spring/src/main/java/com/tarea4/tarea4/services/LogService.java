package com.tarea4.tarea4.services;

import com.tarea4.tarea4.models.Log;
import com.tarea4.tarea4.models.LogRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class LogService{
    private final LogRepository logRepository;
    public LogService(LogRepository logRepository){
        this.logRepository = logRepository;
    }

    @Transactional
    public Log guardar(String mensaje){
        return logRepository.save(new Log(mensaje));
    }

    @Transactional(readOnly = true)
    public List<Log> obtenerTodos(){
        return logRepository.findAllByOrderByFechaDesc();
    }
}