package com.tarea4.tarea4.models;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

@Repository
public interface AvistamientoRepository extends JpaRepository<Avistamiento, Integer>{
    List<Avistamiento> findAllByOrderByFechaHoraDesc();
    @Query("""
        SELECT a
        FROM Avistamiento a
        JOIN a.ave ave
        JOIN a.voluntario v
        JOIN v.comuna c
        WHERE LOWER(ave.nombre) LIKE LOWER(CONCAT('%', : texto, '%'))
            OR LOWER(v.nombre) LIKE LOWER(CONCAT('%', :texto, '%'))
            OR LOWER(c.nombre) LIKE LOWER(CONCAT('%', :texto, '%'))
        ORDER BY a.fechaHora DESC
        """)

    List<Avistamiento> buscarPorTexto(
        @Param("texto") String texto
    );
}