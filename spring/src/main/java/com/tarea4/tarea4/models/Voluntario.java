package com.tarea4.tarea4.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "voluntario")
public class Voluntario{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre", length = 80)
    private String nombre;
    
    @Column(name = "email", length = 30)
    private String email;

    @Column(name = "telefono", length = 15)
    private String telefono;

    @Column(name = "fecha_ingreso")
    private LocalDateTime fechaRegistro;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "comuna_id")
    private Comuna comuna;

    @OneToMany(mappedBy = "voluntario")
    private List<Avistamiento> avistamientos;

    public Voluntario(){
    }

    public Integer getId(){
        return id;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email = email;
    }

    public String getTelefono(){
        return telefono;
    }

    public void setTelefono(String telefono){
        this.telefono = telefono;
    }

    public LocalDateTime getFechaRegistro(){
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro){
        this.fechaRegistro = fechaRegistro;
    }

    public Comuna getComuna(){
        return comuna;
    }

    public void setComuna(Comuna comuna){
        this.comuna = comuna;
    }

    public List<Avistamiento> getAvistamientos(){
        return avistamientos;
    }

    public void setAvistamientos(List<Avistamiento> avistamientos){
        this.avistamientos = avistamientos;
    }
}