package com.gestion.proyectos.sistema_proyectos.model.embeddable;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Embeddable
@Data
public class ContactoCliente {
    private String nombreRepresentante;
    private String emailContacto;
    private String telefono;
}