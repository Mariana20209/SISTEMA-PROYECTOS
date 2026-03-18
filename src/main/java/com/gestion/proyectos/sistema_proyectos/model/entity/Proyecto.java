package com.gestion.proyectos.sistema_proyectos.model.entity;

import com.gestion.proyectos.sistema_proyectos.model.embeddable.ContactoCliente;
import com.gestion.proyectos.sistema_proyectos.model.enums.EstadoProyecto;
import com.gestion.proyectos.sistema_proyectos.model.enums.Prioridad;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "proyectos")
@Data
@EqualsAndHashCode(callSuper = true)
public class Proyecto extends BaseEntity {

    private String nombre;
    private String descripcion;

    @Enumerated(EnumType.STRING)
    private EstadoProyecto estado;

    @Embedded
    private ContactoCliente contacto;
    
    @Enumerated(EnumType.STRING)
private Prioridad prioridad;
}