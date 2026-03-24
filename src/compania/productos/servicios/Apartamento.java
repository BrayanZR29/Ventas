package compania.productos.servicios;

import compania.productos.PropiedadInmobiliaria;

public class Apartamento extends PropiedadInmobiliaria {
    private int numeroPiso;
    private boolean tieneAscensor;
    public Apartamento(String direccion, double precio, double area, int numeroPiso, boolean tieneAscensor) {
        super(direccion, precio, area);
        this.numeroPiso = numeroPiso;
        this.tieneAscensor = tieneAscensor;
    }
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Número de piso: " + numeroPiso);
        System.out.println("Ascensor: " + (tieneAscensor ? "Sí" : "No"));
    }
}