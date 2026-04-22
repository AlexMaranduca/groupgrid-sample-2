package com.company.groupgridsample.view.detalleofertadeventa;

import com.vaadin.flow.data.renderer.ComponentRenderer;
import com.vaadin.flow.data.renderer.Renderer;
import com.vaadin.flow.router.Route;
import com.company.groupgridsample.entity.DetalleOfertaDeVenta;
import com.company.groupgridsample.entity.OfertaDeVenta;
import com.company.groupgridsample.entity.OfertaVentaOrganizacion;
import io.jmix.flowui.UiComponents;
import io.jmix.flowui.component.checkbox.JmixCheckbox;
import io.jmix.flowui.component.grid.DataGrid;
import io.jmix.flowui.model.CollectionLoader;
import io.jmix.flowui.view.DefaultMainViewParent;
import io.jmix.flowui.view.DialogMode;
import io.jmix.flowui.view.LookupComponent;
import io.jmix.flowui.view.StandardListView;
import io.jmix.flowui.view.Subscribe;
import io.jmix.flowui.view.Supply;
import io.jmix.flowui.view.Target;
import io.jmix.flowui.view.ViewComponent;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;
import org.springframework.beans.factory.annotation.Autowired;

@Route(value = "detalle-oferta-de-venta", layout = DefaultMainViewParent.class)
@ViewController(id = "DetalleOfertaDeVenta.list")
@ViewDescriptor(path = "detalle-oferta-de-venta-list-view.xml")
@LookupComponent("detalleOfertaDeVentasDataGrid")
@DialogMode(width = "64em")
public class DetalleOfertaDeVentaListView extends StandardListView<DetalleOfertaDeVenta> {

    @ViewComponent
    private DataGrid<OfertaVentaOrganizacion> grupoCentrosGrid;
    @ViewComponent
    private DataGrid<OfertaDeVenta> ofertaDeVentaGrid;
    @ViewComponent
    private CollectionLoader<DetalleOfertaDeVenta> detalleOfertaDeVentasDl;
    @ViewComponent
    private CollectionLoader<OfertaDeVenta> ofertaDeVentaDl;


    @Autowired
    private UiComponents uiComponents;

    @Subscribe(id = "detalleOfertaDeVentasDl", target = Target.DATA_LOADER)
    public void onDetalleOfertaDeVentasDlPreLoad(final CollectionLoader.PreLoadEvent<DetalleOfertaDeVenta> event) {
        if (ofertaDeVentaGrid.getSingleSelectedItem() == null || grupoCentrosGrid.getSingleSelectedItem() == null) {
            event.preventLoad();
        }
    }

    @Subscribe
    public void onInit(final InitEvent event) {
        ofertaDeVentaDl.load();
    }

    @Subscribe
    public void onBeforeShow(final BeforeShowEvent event) {
        ofertaDeVentaGrid.addSelectionListener(e -> {
            if (e.getAllSelectedItems().isEmpty()) {
                grupoCentrosGrid.setItems();
            } else {
                grupoCentrosGrid.setItems(ofertaDeVentaGrid.getSingleSelectedItem().getOfertaVentaOrganizacion());
                if (!grupoCentrosGrid.getSelectedItems().isEmpty()) {
                    detalleOfertaDeVentasDl.setParameter("ofertaDeVenta", ofertaDeVentaGrid.getSingleSelectedItem());
                    detalleOfertaDeVentasDl.setParameter("ofertaVentaOrganizacion", grupoCentrosGrid.getSingleSelectedItem());
                    detalleOfertaDeVentasDl.load();
                }
            }
        });
        grupoCentrosGrid.addSelectionListener(e -> {
            if (!e.getAllSelectedItems().isEmpty()) {
                detalleOfertaDeVentasDl.setParameter("ofertaDeVenta", ofertaDeVentaGrid.getSingleSelectedItem());
                detalleOfertaDeVentasDl.setParameter("ofertaVentaOrganizacion", grupoCentrosGrid.getSingleSelectedItem());
                detalleOfertaDeVentasDl.load();
            }
        });
    }

    @Supply(to = "detalleOfertaDeVentasDataGrid.cartel", subject = "renderer")
    private Renderer<DetalleOfertaDeVenta> detalleOfertaDeVentasDataGridCartelRenderer() {
        return new ComponentRenderer<>(
                () -> {
                    JmixCheckbox checkbox = uiComponents.create(JmixCheckbox.class);
                    checkbox.setReadOnly(true);
                    return checkbox;
                },
                (checkbox, ofertaDeVenta) -> checkbox.setValue(ofertaDeVenta.getCartel())
        );
    }

    @Supply(to = "detalleOfertaDeVentasDataGrid.cabecera", subject = "renderer")
    private Renderer<DetalleOfertaDeVenta> detalleOfertaDeVentasDataGridCabeceraRenderer() {
        return new ComponentRenderer<>(
                () -> {
                    JmixCheckbox checkbox = uiComponents.create(JmixCheckbox.class);
                    checkbox.setReadOnly(true);
                    return checkbox;
                },
                (checkbox, ofertaDeVenta) -> checkbox.setValue(ofertaDeVenta.getCabecera())
        );
    }

    @Supply(to = "grupoCentrosGrid.ivaIncluido", subject = "renderer")
    private Renderer<Object> grupoCentrosGridIvaIncluidoRenderer() {
        return new ComponentRenderer<>(
                () -> {
                    JmixCheckbox checkbox = uiComponents.create(JmixCheckbox.class);
                    checkbox.setReadOnly(true);
                    return checkbox;
                },
                (checkbox, item) -> checkbox.setValue(((OfertaVentaOrganizacion) item).getIvaIncluido())
        );
    }
}