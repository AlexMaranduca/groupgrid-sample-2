package com.company.groupgridsample.app;

import com.company.groupgridsample.entity.*;
import io.jmix.core.DataManager;
import io.jmix.core.SaveContext;
import io.jmix.core.security.SystemAuthenticator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationStartedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component
public class DataInitializer {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private static final String[] GESTORES = {
            "Ana García",
            "Luis Martínez",
            "Carmen López",
            "Javier Ruiz",
            "María Fernández",
            "David Sánchez",
            "Laura Pérez"
    };

    private final DataManager dataManager;
    private final SystemAuthenticator systemAuthenticator;

    public DataInitializer(DataManager dataManager, SystemAuthenticator systemAuthenticator) {
        this.dataManager = dataManager;
        this.systemAuthenticator = systemAuthenticator;
    }

    @EventListener
    public void onStarted(ApplicationStartedEvent event) {
        systemAuthenticator.runWithSystem(this::initializeData);
    }

    private void initializeData() {
        if (!dataManager.load(OfertaDeVenta.class).all().list().isEmpty()) {
            log.info("Data already initialized, skipping.");
            return;
        }

        log.info("Initializing sample data...");

        TipoPublicidad tipoPubliFolleto = dataManager.create(TipoPublicidad.class);
        tipoPubliFolleto.setDescripcion("FOLLETO");

        TipoPublicidad tipoPubliInternas = dataManager.create(TipoPublicidad.class);
        tipoPubliInternas.setDescripcion("INTERNAS");

        TipoOferta tipoOfertaSimple = dataManager.create(TipoOferta.class);
        tipoOfertaSimple.setDescripcion("SIMPLE");

        TipoOferta tipoOfertaCompleja = dataManager.create(TipoOferta.class);
        tipoOfertaCompleja.setDescripcion("COMPLEJA");

        GrupoCentroVenta grupoOV01 = dataManager.create(GrupoCentroVenta.class);
        grupoOV01.setCodigo("OV01");
        grupoOV01.setDescripcion("Supermercado");

        GrupoCentroVenta grupoOV02 = dataManager.create(GrupoCentroVenta.class);
        grupoOV02.setCodigo("OV02");
        grupoOV02.setDescripcion("Cash");

        SaveContext sc1 = new SaveContext()
                .saving(tipoPubliFolleto, tipoPubliInternas,
                        tipoOfertaSimple, tipoOfertaCompleja,
                        grupoOV01, grupoOV02);
        dataManager.save(sc1);

        List<OfertaDeVenta> ofertas = new ArrayList<>();
        SaveContext sc2 = new SaveContext();
        for (int i = 1; i <= 3; i++) {
            OfertaDeVenta oferta = dataManager.create(OfertaDeVenta.class);
            oferta.setDescripcion("Oferta de prueba " + i);
            oferta.setFechaInicio(LocalDate.now().plusDays((i - 1) * 14L));
            oferta.setFechaFin(LocalDate.now().plusDays((i - 1) * 14L + 7));
            oferta.setFechaEntrega(LocalDate.now().plusDays((i - 1) * 14L + 3));
            oferta.setFechaCierre(LocalDate.now().plusDays((i - 1) * 14L + 30));
            ofertas.add(oferta);
            sc2.saving(oferta);

            OfertaVentaTipoPublicidad pubFolleto = dataManager.create(OfertaVentaTipoPublicidad.class);
            pubFolleto.setOfertaDeVenta(oferta);
            pubFolleto.setTipoPublicidad(tipoPubliFolleto);
            sc2.saving(pubFolleto);

            OfertaVentaTipoPublicidad pubInternas = dataManager.create(OfertaVentaTipoPublicidad.class);
            pubInternas.setOfertaDeVenta(oferta);
            pubInternas.setTipoPublicidad(tipoPubliInternas);
            sc2.saving(pubInternas);
        }
        dataManager.save(sc2);

        List<OfertaVentaOrganizacion> organizaciones = new ArrayList<>();
        SaveContext sc3 = new SaveContext();
        for (OfertaDeVenta oferta : ofertas) {
            OfertaVentaOrganizacion org1 = dataManager.create(OfertaVentaOrganizacion.class);
            org1.setOfertaDeVenta(oferta);
            org1.setGrupoCentros(grupoOV01);
            org1.setIvaIncluido(Boolean.TRUE);
            sc3.saving(org1);
            organizaciones.add(org1);

            OfertaVentaOrganizacion org2 = dataManager.create(OfertaVentaOrganizacion.class);
            org2.setOfertaDeVenta(oferta);
            org2.setGrupoCentros(grupoOV02);
            org2.setIvaIncluido(Boolean.FALSE);
            sc3.saving(org2);
            organizaciones.add(org2);
        }
        dataManager.save(sc3);

        OfertaDeVenta primeraOferta = ofertas.get(0);
        OfertaVentaOrganizacion primeraOrg = organizaciones.get(0);

        log.info("Creating 1200 DetalleOfertaDeVenta records across {} gestores for offer '{}' / group '{}'",
                GESTORES.length, primeraOferta.getDescripcion(), primeraOrg.getGrupoCentros().getCodigo());

        Random rnd = new Random(42);
        SaveContext sc4 = new SaveContext();
        int total = 1200;
        int perGestor = total / GESTORES.length;
        int remainder = total - perGestor * GESTORES.length;

        int counter = 0;
        for (int g = 0; g < GESTORES.length; g++) {
            int count = perGestor + (g < remainder ? 1 : 0);
            String gestor = GESTORES[g];
            for (int i = 0; i < count; i++) {
                counter++;
                DetalleOfertaDeVenta d = dataManager.create(DetalleOfertaDeVenta.class);
                d.setOfertaDeVenta(primeraOferta);
                d.setOfertaVentaOrganizacion(primeraOrg);
                d.setNombreGestorDeCuenta(gestor);
                d.setCodigoArticulo(String.format("ART%06d", counter));
                d.setDescripcion("Artículo " + counter + " - " + gestor);
                d.setConjunto("C" + (counter % 20));
                d.setCodigoOferta("OF" + (counter % 50));
                d.setTipoOferta(rnd.nextBoolean() ? tipoOfertaSimple : tipoOfertaCompleja);

                BigDecimal precioBase = new BigDecimal(1 + rnd.nextInt(2000)).movePointLeft(2);
                d.setPrecioBase(precioBase);
                d.setPrecioBaseConIva(precioBase.multiply(new BigDecimal("1.21")).setScale(2, java.math.RoundingMode.HALF_EVEN));
                d.setPrecioOfertaSimple(precioBase.multiply(new BigDecimal("0.80")).setScale(2, java.math.RoundingMode.HALF_EVEN));
                d.setPrecioOfertaSimpleConIva(precioBase.multiply(new BigDecimal("0.97")).setScale(2, java.math.RoundingMode.HALF_EVEN));
                d.setPrecioOfertaCompleja(precioBase.multiply(new BigDecimal("1.50")).setScale(2, java.math.RoundingMode.HALF_EVEN));
                d.setPrecioOfertaComplejaConIva(precioBase.multiply(new BigDecimal("1.82")).setScale(2, java.math.RoundingMode.HALF_EVEN));
                d.setPrecioUnitarioOfSimple(precioBase.multiply(new BigDecimal("0.80")).setScale(2, java.math.RoundingMode.HALF_EVEN));
                d.setPrecioUnitarioOfSimpleConIva(precioBase.multiply(new BigDecimal("0.97")).setScale(2, java.math.RoundingMode.HALF_EVEN));
                d.setPrecioUnitarioOfCompleja(precioBase.multiply(new BigDecimal("0.75")).setScale(2, java.math.RoundingMode.HALF_EVEN));
                d.setPrecioUnitarioOfComplejaConIva(precioBase.multiply(new BigDecimal("0.91")).setScale(2, java.math.RoundingMode.HALF_EVEN));
                d.setEquivalenciaOfertaSimple(new BigDecimal(rnd.nextInt(1000)).movePointLeft(2));
                d.setEquivalenciaOfertaCompleja(new BigDecimal(rnd.nextInt(1000)).movePointLeft(2));
                d.setPorcentajeOferta(new BigDecimal(5 + rnd.nextInt(50)));
                d.setUnidadesOferta(new BigDecimal(1 + rnd.nextInt(6)));
                d.setCartel(rnd.nextInt(3) != 0);
                d.setCabecera(rnd.nextInt(4) == 0);
                d.setObservaciones(i % 10 == 0 ? "Observación ejemplo " + counter : null);

                sc4.saving(d);

                if (counter % 200 == 0) {
                    dataManager.save(sc4);
                    sc4 = new SaveContext();
                }
            }
        }
        dataManager.save(sc4);

        log.info("Sample data initialized: {} DetalleOfertaDeVenta records created.", counter);
    }
}