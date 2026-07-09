package com.techlab.ecommerce.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Estado
 */
@Entity
@Table(name = "estados")
public class Estado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "descripcion_estado", nullable = false, length = 50)
    private String descripcionEstado;

    public Estado(){
        this.id = 1;
        this.descripcionEstado = "Pendiente";
    }

    public Estado(int id, String descripcion){
        this.id = id;
        this.descripcionEstado = descripcion;
    }

    public int getId(){return id;}
    public void setId(int id){this.id = id;}
    public String getEstado(){return descripcionEstado;}
    public void setEstado(String descripcion){this.descripcionEstado = descripcion;}
}
