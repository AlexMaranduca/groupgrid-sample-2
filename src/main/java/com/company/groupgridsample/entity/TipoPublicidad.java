package com.company.groupgridsample.entity;

import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@JmixEntity
@Table(name = "TIPO_PUBLICIDAD")
@Entity
public class TipoPublicidad extends EntidadBase {
    @Column(name = "DESCRIPCION")
    private String descripcion;

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

}