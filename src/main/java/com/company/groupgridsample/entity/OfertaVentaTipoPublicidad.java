package com.company.groupgridsample.entity;

import io.jmix.core.DeletePolicy;
import io.jmix.core.entity.annotation.OnDeleteInverse;
import io.jmix.core.metamodel.annotation.Composition;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;

import java.util.List;

@Table(name = "OFERTA_VENTA_TIPO_PUBLICIDAD", indexes = {
        @Index(name = "IDX_OFERTA_VENTA_TIPO_PUBLICIDAD_TIPO_PUBLICIDAD", columnList = "TIPO_PUBLICIDAD_ID"),
        @Index(name = "IDX_OFERTA_VENTA_TIPO_PUBLICIDAD_OFERTA_DE_VENTA", columnList = "OFERTA_DE_VENTA_ID")
})
@JmixEntity
@Entity
public class OfertaVentaTipoPublicidad extends EntidadBase {

    @InstanceName
    @OnDeleteInverse(DeletePolicy.UNLINK)
    @JoinColumn(name = "TIPO_PUBLICIDAD_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private TipoPublicidad tipoPublicidad;

    @OnDeleteInverse(DeletePolicy.CASCADE)
    @JoinColumn(name = "OFERTA_DE_VENTA_ID", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private OfertaDeVenta ofertaDeVenta;

    @Composition
    @OneToMany(mappedBy = "ofertaVentaTipoPublicidad")
    private List<DetOfVentaTipoPubli> detOfVentaTipoPubli;

    public TipoPublicidad getTipoPublicidad() { return tipoPublicidad; }
    public void setTipoPublicidad(TipoPublicidad tipoPublicidad) { this.tipoPublicidad = tipoPublicidad; }

    public OfertaDeVenta getOfertaDeVenta() { return ofertaDeVenta; }
    public void setOfertaDeVenta(OfertaDeVenta ofertaDeVenta) { this.ofertaDeVenta = ofertaDeVenta; }

    public List<DetOfVentaTipoPubli> getDetOfVentaTipoPubli() { return detOfVentaTipoPubli; }
    public void setDetOfVentaTipoPubli(List<DetOfVentaTipoPubli> detOfVentaTipoPubli) { this.detOfVentaTipoPubli = detOfVentaTipoPubli; }
}
