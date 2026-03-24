package compania.productos.servicios;

import compania.productos.PropiedadInmobiliaria;

public class Hectareas extends PropiedadInmobiliaria {
    private boolean esCultivable;
    public Hectareas(String direccion, double precio, double area, boolean esCultivable) {
        super(direccion, precio, area);
        this.esCultivable = esCultivable;
    }
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Es cultivable: " + (esCultivable ? "Sí" : "No"));
    }
}
