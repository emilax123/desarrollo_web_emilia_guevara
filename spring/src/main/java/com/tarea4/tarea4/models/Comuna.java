package com.tarea4.tarea4.models;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "comuna")
public class Comuna{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre", length = 40)
    private String nombre;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "region_id")
    private Region region;

    @OneToMany(mappedBy = "comuna")
    private List<Voluntario> voluntarios;

    public Comuna(){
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

    public Region getRegion(){
        return region;
    }

    public void setRegion(Region region){
        this.region = region;
    }

    public List<Voluntario> getVoluntarios(){
        return voluntarios;
    }

    public void setVoluntarios(List<Voluntario> voluntarios){
        this.voluntarios = voluntarios;
    }
}
