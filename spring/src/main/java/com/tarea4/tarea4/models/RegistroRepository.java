package com.tarea4.tarea4.models;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RegistroRepository extends JpaRepository<Registro, Integer>{
    @Query("""
        SELECT r
        FROM Registro r
        JOIN FETCH r.avistamiento a
        JOIN FETCH a.voluntario v
        JOIN FETCH v.comuna c
        WHERE r.eliminada = false
        ORDER BY a.fechaHora DESC
        """)

    List<Registro> buscarTodosRegistros();

    long countByEliminadaFalse();
    long countByEliminadaTrue();
}