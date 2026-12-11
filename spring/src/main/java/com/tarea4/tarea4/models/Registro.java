package com.tarea4.tarea4.models;

import jakarta.persistence.*;

@Entity
@Table(name = "registro")
public class Registro{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ruta_archivo", length = 200)
    private String rutaArchivo;

    @Column(name = "nombre_archivo", length = 100)
    private String nombreArchivo;

    @Column(name = "eliminada")
    private boolean eliminada = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "avistamiento_id")
    private Avistamiento avistamiento;

    public Registro(){
    }

    public Integer getId(){
        return id;
    }

    public String getRutaArchivo(){
        return rutaArchivo;
    }

    public void setRutaArchivo(String rutaArchivo){
        this.rutaArchivo = rutaArchivo;
    }

    public String getNombreArchivo(){
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo){
        this.nombreArchivo = nombreArchivo;
    }

    public void setEliminada(boolean eliminada){
        this.eliminada = eliminada;
    }

    public Avistamiento getAvistamiento(){
        return avistamiento;
    }

    public void setAvistamiento(Avistamiento avistamiento){
        this.avistamiento = avistamiento;
    }

    public boolean isEliminada(){
        return eliminada;
    }

    public void setEliminado(boolean eliminada){
        this.eliminada = eliminada;
    }
}