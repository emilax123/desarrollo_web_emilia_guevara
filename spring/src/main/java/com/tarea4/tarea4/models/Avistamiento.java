package com.tarea4.tarea4.models;

import java.time.LocalDateTime;
import java.util.List;
import jakarta.persistence.*;
import java.util.ArrayList;

@Entity
@Table(name = "avistamiento")
public class Avistamiento{
    @Id
    
    @GeneratedValue(
        strategy = GenerationType.IDENTITY
    )
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "voluntario_id")
    private Voluntario voluntario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ave_id")
    private Ave ave;

    @Column(name = "fecha_hora")
    private LocalDateTime fechaHora;

    @Column(name = "lugar", length = 70)
    private String lugar;

    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @OneToMany(mappedBy = "avistamiento")
    private List<Registro> registros = new ArrayList<>();

    @OneToMany(mappedBy = "avistamiento")
    private List<Nota> notas = new ArrayList<>();

    public Avistamiento(){
    }

    public Integer getId(){
        return id;
    }

    public Voluntario getVoluntario(){
        return voluntario;
    }

    public void setVoluntario(Voluntario voluntario){
        this.voluntario = voluntario;
    }

    public Ave getAve(){
        return ave;
    }

    public void setAve(Ave ave){
        this.ave = ave;
    }

    public LocalDateTime getFechaHora(){
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora){
        this.fechaHora = fechaHora;
    }

    public String getLugar(){
        return lugar;
    }

    public void setLugar(String lugar){
        this.lugar = lugar;
    }

    public String getDescripcion(){
        return descripcion;
    }

    public void setDescripcion(String descripcion){
        this.descripcion = descripcion;
    }

    public List<Registro> getRegistros(){
        return registros;
    }

    public void setRegistros(List<Registro> registros){
        this.registros = registros;
    }

    public List<Nota> getNotas(){
        return notas;
    }

    public void setNotas(List<Nota> notas){
        this.notas = notas;
    }
}
