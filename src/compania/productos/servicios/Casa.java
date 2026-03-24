package compania.productos.servicios;

import compania.productos.PropiedadInmobiliaria;

public class Casa extends PropiedadInmobiliaria {
    private int numeroHabitaciones;
    private boolean tieneJardin;
    public Casa(String direccion, double precio, double area, int numeroHabitaciones, boolean tieneJardin) {
        super(direccion, precio, area);
        this.numeroHabitaciones = numeroHabitaciones;
        this.tieneJardin = tieneJardin;
    }
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Habitaciones: " + numeroHabitaciones);
        System.out.println("Jardín: " + (tieneJardin ? "Sí" : "No"));
    }
}
