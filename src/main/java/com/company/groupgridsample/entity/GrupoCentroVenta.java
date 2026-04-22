package com.company.groupgridsample.entity;

import io.jmix.core.MetadataTools;
import io.jmix.core.metamodel.annotation.DependsOnProperties;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@JmixEntity
@Table(name = "GRUPO_CENTRO_VENTA")
@Entity
public class GrupoCentroVenta extends EntidadBase {
    @Column(name = "CODIGO", nullable = false)
    @NotNull
    private String codigo;

    @Column(name = "DESCRIPCION", nullable = false)
    @NotNull
    private String descripcion;

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    @InstanceName
    @DependsOnProperties({"codigo", "descripcion"})
    public String getInstanceName(MetadataTools metadataTools) {
        return String.format("%s %s",
                metadataTools.format(codigo),
                metadataTools.format(descripcion));
    }
}
