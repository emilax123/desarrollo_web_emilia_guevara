package com.tarea4.tarea4.models;

import  jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "ave")
public class Ave{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", length = 40)
    private String nombre;

    @OneToMany(mappedBy = "ave")
    private List<Avistamiento> avistamientos;

    public Ave(){
    }

    public Long getId(){
        return id;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public List<Avistamiento> getAvistamientos(){
        return avistamientos;
    }

    public void setAvistamientos(List<Avistamiento> avistamiento){
        this.avistamientos = avistamientos;
    }
}