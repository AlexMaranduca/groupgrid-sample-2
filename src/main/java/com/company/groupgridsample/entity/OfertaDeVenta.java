package com.company.groupgridsample.entity;

import io.jmix.core.metamodel.annotation.Composition;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.util.List;

@JmixEntity
@Table(name = "OFERTA_DE_VENTA")
@Entity
public class OfertaDeVenta extends EntidadBase {
    @InstanceName
    @Column(name = "DESCRIPCION", nullable = false)
    private String descripcion;

    @Column(name = "FECHA_INICIO", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "FECHA_FIN", nullable = false)
    private LocalDate fechaFin;

    @Column(name = "FECHA_ENTREGA")
    private LocalDate fechaEntrega;

    @Column(name = "FECHA_CIERRE")
    private LocalDate fechaCierre;

    @Composition
    @OneToMany(mappedBy = "ofertaDeVenta")
    private List<OfertaVentaOrganizacion> ofertaVentaOrganizacion;

    @Composition
    @OneToMany(mappedBy = "ofertaDeVenta")
    private List<OfertaVentaTipoPublicidad> ofertaVentaTipoPublicidad;

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }

    public LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }

    public LocalDate getFechaEntrega() { return fechaEntrega; }
    public void setFechaEntrega(LocalDate fechaEntrega) { this.fechaEntrega = fechaEntrega; }

    public LocalDate getFechaCierre() { return fechaCierre; }
    public void setFechaCierre(LocalDate fechaCierre) { this.fechaCierre = fechaCierre; }

    public List<OfertaVentaOrganizacion> getOfertaVentaOrganizacion() { return ofertaVentaOrganizacion; }
    public void setOfertaVentaOrganizacion(List<OfertaVentaOrganizacion> ofertaVentaOrganizacion) { this.ofertaVentaOrganizacion = ofertaVentaOrganizacion; }

    public List<OfertaVentaTipoPublicidad> getOfertaVentaTipoPublicidad() { return ofertaVentaTipoPublicidad; }
    public void setOfertaVentaTipoPublicidad(List<OfertaVentaTipoPublicidad> ofertaVentaTipoPublicidad) { this.ofertaVentaTipoPublicidad = ofertaVentaTipoPublicidad; }
}
