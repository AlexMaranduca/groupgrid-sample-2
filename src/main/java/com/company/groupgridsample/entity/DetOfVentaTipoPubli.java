package com.company.groupgridsample.entity;

import io.jmix.core.DeletePolicy;
import io.jmix.core.entity.annotation.OnDeleteInverse;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;

import java.time.LocalDate;

@JmixEntity
@Table(name = "DET_OF_VENTA_TIPO_PUBLI", indexes = {
        @Index(name = "IDX_DET_OF_VENTA_TIPO_PUBLI_OFERTA_VENTA_TIPO_PUBLICIDAD", columnList = "OFERTA_VENTA_TIPO_PUBLICIDAD_ID"),
        @Index(name = "IDX_DET_OF_VENTA_TIPO_PUBLI_DETALLE_OFERTA_DE_VENTA", columnList = "DETALLE_OFERTA_DE_VENTA_ID")
})
@Entity
public class DetOfVentaTipoPubli extends EntidadBase {
    @Column(name = "ACTIVA")
    private Boolean activa;

    @Column(name = "ANUNCIADO_DESDE")
    private LocalDate anunciadoDesde;

    @Column(name = "ANUNCIADO_HASTA")
    private LocalDate anunciadoHasta;

    @OnDeleteInverse(DeletePolicy.CASCADE)
    @JoinColumn(name = "OFERTA_VENTA_TIPO_PUBLICIDAD_ID", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private OfertaVentaTipoPublicidad ofertaVentaTipoPublicidad;

    @OnDeleteInverse(DeletePolicy.CASCADE)
    @JoinColumn(name = "DETALLE_OFERTA_DE_VENTA_ID", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private DetalleOfertaDeVenta detalleOfertaDeVenta;

    public Boolean getActiva() { return activa; }
    public void setActiva(Boolean activa) { this.activa = activa; }

    public LocalDate getAnunciadoDesde() { return anunciadoDesde; }
    public void setAnunciadoDesde(LocalDate anunciadoDesde) { this.anunciadoDesde = anunciadoDesde; }

    public LocalDate getAnunciadoHasta() { return anunciadoHasta; }
    public void setAnunciadoHasta(LocalDate anunciadoHasta) { this.anunciadoHasta = anunciadoHasta; }

    public OfertaVentaTipoPublicidad getOfertaVentaTipoPublicidad() { return ofertaVentaTipoPublicidad; }
    public void setOfertaVentaTipoPublicidad(OfertaVentaTipoPublicidad ofertaVentaTipoPublicidad) { this.ofertaVentaTipoPublicidad = ofertaVentaTipoPublicidad; }

    public DetalleOfertaDeVenta getDetalleOfertaDeVenta() { return detalleOfertaDeVenta; }
    public void setDetalleOfertaDeVenta(DetalleOfertaDeVenta detalleOfertaDeVenta) { this.detalleOfertaDeVenta = detalleOfertaDeVenta; }
}