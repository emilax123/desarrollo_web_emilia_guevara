package com.tarea4.tarea4.models;

import java.util.List;
import jakarta.persistence.*;

@Entity
@Table(name = "nota")
public class Nota {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "avistamiento_id")
    private Avistamiento avistamiento;

    @Column(name = "nota")
    private Integer nota;

    public Nota(){
    }

    public Integer getId(){
        return id;
    }

    public Avistamiento getAvistamiento(){
        return avistamiento;
    }

    public void setAvistamiento(Avistamiento avistamiento){
        this.avistamiento = avistamiento;
    }

    public Integer getNota(){
        return nota;
    }

    public void setNota(Integer nota){
        this.nota = nota;
    }
}
