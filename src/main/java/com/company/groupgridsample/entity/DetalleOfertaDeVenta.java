package com.company.groupgridsample.entity;

import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@JmixEntity
@Table(name = "DETALLE_OFERTA_DE_VENTA", indexes = {
        @Index(name = "IDX_DETALLE_OFERTA_DE_VENTA_OFERTA_DE_VENTA", columnList = "OFERTA_DE_VENTA_ID"),
        @Index(name = "IDX_DETALLE_OFERTA_DE_VENTA_OFERTA_VENTA_ORGANIZACION", columnList = "OFERTA_VENTA_ORGANIZACION_ID"),
        @Index(name = "IDX_DETALLE_OFERTA_DE_VENTA_TIPO_OFERTA", columnList = "TIPO_OFERTA_ID")
})
@Entity
public class DetalleOfertaDeVenta extends EntidadBase {
    @JoinColumn(name = "OFERTA_DE_VENTA_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private OfertaDeVenta ofertaDeVenta;

    @JoinColumn(name = "OFERTA_VENTA_ORGANIZACION_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private OfertaVentaOrganizacion ofertaVentaOrganizacion;

    @Column(name = "CODIGO_ARTICULO", nullable = false)
    @NotNull
    private String codigoArticulo;

    @Column(name = "DESCRIPCION")
    private String descripcion;

    @Column(name = "PRECIO_BASE", precision = 11, scale = 2)
    private BigDecimal precioBase;

    @Column(name = "PRECIO_BASE_CON_IVA", precision = 11, scale = 2)
    private BigDecimal precioBaseConIva;

    @Column(name = "PRECIO_OFERTA_SIMPLE", precision = 11, scale = 2)
    private BigDecimal precioOfertaSimple;

    @Column(name = "PRECIO_OFERTA_SIMPLE_CON_IVA", precision = 11, scale = 2)
    private BigDecimal precioOfertaSimpleConIva;

    @Column(name = "PRECIO_OFERTA_COMPLEJA", precision = 11, scale = 2)
    private BigDecimal precioOfertaCompleja;

    @Column(name = "PRECIO_OFERTA_COMPLEJA_CON_IVA", precision = 11, scale = 2)
    private BigDecimal precioOfertaComplejaConIva;

    @JoinColumn(name = "TIPO_OFERTA_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private TipoOferta tipoOferta;

    @Column(name = "PORCENTAJE_OFERTA", precision = 11, scale = 2)
    private BigDecimal porcentajeOferta;

    @Column(name = "UNIDADES_OFERTA", precision = 11, scale = 2)
    private BigDecimal unidadesOferta;

    @Column(name = "CONJUNTO")
    private String conjunto;

    @Column(name = "CODIGO_OFERTA")
    private String codigoOferta;

    @Column(name = "OBSERVACIONES")
    @Lob
    private String observaciones;

    @Column(name = "CARTEL")
    private Boolean cartel;

    @Column(name = "CABECERA")
    private Boolean cabecera;

    @Column(name = "NOMBRE_GESTOR_DE_CUENTA")
    private String nombreGestorDeCuenta;

    @Column(name = "PRECIO_UNITARIO_OF_SIMPLE", precision = 11, scale = 2)
    private BigDecimal precioUnitarioOfSimple;

    @Column(name = "PRECIO_UNITARIO_OF_SIMPLE_CON_IVA", precision = 11, scale = 2)
    private BigDecimal precioUnitarioOfSimpleConIva;

    @Column(name = "PRECIO_UNITARIO_OF_COMPLEJA", precision = 11, scale = 2)
    private BigDecimal precioUnitarioOfCompleja;

    @Column(name = "PRECIO_UNITARIO_OF_COMPLEJA_CON_IVA", precision = 11, scale = 2)
    private BigDecimal precioUnitarioOfComplejaConIva;

    @Column(name = "EQUIVALENCIA_OFERTA_SIMPLE", precision = 11, scale = 2)
    private BigDecimal equivalenciaOfertaSimple;

    @Column(name = "EQUIVALENCIA_OFERTA_COMPLEJA", precision = 11, scale = 2)
    private BigDecimal equivalenciaOfertaCompleja;

    public OfertaDeVenta getOfertaDeVenta() { return ofertaDeVenta; }
    public void setOfertaDeVenta(OfertaDeVenta ofertaDeVenta) { this.ofertaDeVenta = ofertaDeVenta; }

    public OfertaVentaOrganizacion getOfertaVentaOrganizacion() { return ofertaVentaOrganizacion; }
    public void setOfertaVentaOrganizacion(OfertaVentaOrganizacion ofertaVentaOrganizacion) { this.ofertaVentaOrganizacion = ofertaVentaOrganizacion; }

    public String getCodigoArticulo() { return codigoArticulo; }
    public void setCodigoArticulo(String codigoArticulo) { this.codigoArticulo = codigoArticulo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public BigDecimal getPrecioBase() { return precioBase; }
    public void setPrecioBase(BigDecimal precioBase) { this.precioBase = precioBase; }

    public BigDecimal getPrecioBaseConIva() { return precioBaseConIva; }
    public void setPrecioBaseConIva(BigDecimal precioBaseConIva) { this.precioBaseConIva = precioBaseConIva; }

    public BigDecimal getPrecioOfertaSimple() { return precioOfertaSimple; }
    public void setPrecioOfertaSimple(BigDecimal precioOfertaSimple) { this.precioOfertaSimple = precioOfertaSimple; }

    public BigDecimal getPrecioOfertaSimpleConIva() { return precioOfertaSimpleConIva; }
    public void setPrecioOfertaSimpleConIva(BigDecimal precioOfertaSimpleConIva) { this.precioOfertaSimpleConIva = precioOfertaSimpleConIva; }

    public BigDecimal getPrecioOfertaCompleja() { return precioOfertaCompleja; }
    public void setPrecioOfertaCompleja(BigDecimal precioOfertaCompleja) { this.precioOfertaCompleja = precioOfertaCompleja; }

    public BigDecimal getPrecioOfertaComplejaConIva() { return precioOfertaComplejaConIva; }
    public void setPrecioOfertaComplejaConIva(BigDecimal precioOfertaComplejaConIva) { this.precioOfertaComplejaConIva = precioOfertaComplejaConIva; }

    public TipoOferta getTipoOferta() { return tipoOferta; }
    public void setTipoOferta(TipoOferta tipoOferta) { this.tipoOferta = tipoOferta; }

    public BigDecimal getPorcentajeOferta() { return porcentajeOferta; }
    public void setPorcentajeOferta(BigDecimal porcentajeOferta) { this.porcentajeOferta = porcentajeOferta; }

    public BigDecimal getUnidadesOferta() { return unidadesOferta; }
    public void setUnidadesOferta(BigDecimal unidadesOferta) { this.unidadesOferta = unidadesOferta; }

    public String getConjunto() { return conjunto; }
    public void setConjunto(String conjunto) { this.conjunto = conjunto; }

    public String getCodigoOferta() { return codigoOferta; }
    public void setCodigoOferta(String codigoOferta) { this.codigoOferta = codigoOferta; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public Boolean getCartel() { return cartel; }
    public void setCartel(Boolean cartel) { this.cartel = cartel; }

    public Boolean getCabecera() { return cabecera; }
    public void setCabecera(Boolean cabecera) { this.cabecera = cabecera; }

    public String getNombreGestorDeCuenta() { return nombreGestorDeCuenta; }
    public void setNombreGestorDeCuenta(String nombreGestorDeCuenta) { this.nombreGestorDeCuenta = nombreGestorDeCuenta; }

    public BigDecimal getPrecioUnitarioOfSimple() { return precioUnitarioOfSimple; }
    public void setPrecioUnitarioOfSimple(BigDecimal precioUnitarioOfSimple) { this.precioUnitarioOfSimple = precioUnitarioOfSimple; }

    public BigDecimal getPrecioUnitarioOfSimpleConIva() { return precioUnitarioOfSimpleConIva; }
    public void setPrecioUnitarioOfSimpleConIva(BigDecimal precioUnitarioOfSimpleConIva) { this.precioUnitarioOfSimpleConIva = precioUnitarioOfSimpleConIva; }

    public BigDecimal getPrecioUnitarioOfCompleja() { return precioUnitarioOfCompleja; }
    public void setPrecioUnitarioOfCompleja(BigDecimal precioUnitarioOfCompleja) { this.precioUnitarioOfCompleja = precioUnitarioOfCompleja; }

    public BigDecimal getPrecioUnitarioOfComplejaConIva() { return precioUnitarioOfComplejaConIva; }
    public void setPrecioUnitarioOfComplejaConIva(BigDecimal precioUnitarioOfComplejaConIva) { this.precioUnitarioOfComplejaConIva = precioUnitarioOfComplejaConIva; }

    public BigDecimal getEquivalenciaOfertaSimple() { return equivalenciaOfertaSimple; }
    public void setEquivalenciaOfertaSimple(BigDecimal equivalenciaOfertaSimple) { this.equivalenciaOfertaSimple = equivalenciaOfertaSimple; }

    public BigDecimal getEquivalenciaOfertaCompleja() { return equivalenciaOfertaCompleja; }
    public void setEquivalenciaOfertaCompleja(BigDecimal equivalenciaOfertaCompleja) { this.equivalenciaOfertaCompleja = equivalenciaOfertaCompleja; }
}