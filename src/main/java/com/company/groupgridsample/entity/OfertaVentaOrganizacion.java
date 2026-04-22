package com.company.groupgridsample.entity;

import io.jmix.core.DeletePolicy;
import io.jmix.core.entity.annotation.OnDeleteInverse;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;

@JmixEntity
@Table(name = "OFERTA_VENTA_ORGANIZACION", indexes = {
        @Index(name = "IDX_OFERTA_VENTA_ORGANIZACION_OFERTA_DE_VENTA", columnList = "OFERTA_DE_VENTA_ID")
})
@Entity
public class OfertaVentaOrganizacion extends EntidadBase {

    @JoinColumn(name = "GRUPO_CENTROS_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private GrupoCentroVenta grupoCentros;

    @Column(name = "IVA_INCLUIDO")
    private Boolean ivaIncluido;

    @InstanceName
    @OnDeleteInverse(DeletePolicy.CASCADE)
    @JoinColumn(name = "OFERTA_DE_VENTA_ID", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private OfertaDeVenta ofertaDeVenta;

    public GrupoCentroVenta getGrupoCentros() { return grupoCentros; }
    public void setGrupoCentros(GrupoCentroVenta grupoCentros) { this.grupoCentros = grupoCentros; }

    public Boolean getIvaIncluido() { return ivaIncluido; }
    public void setIvaIncluido(Boolean ivaIncluido) { this.ivaIncluido = ivaIncluido; }

    public OfertaDeVenta getOfertaDeVenta() { return ofertaDeVenta; }
    public void setOfertaDeVenta(OfertaDeVenta ofertaDeVenta) { this.ofertaDeVenta = ofertaDeVenta; }
}
