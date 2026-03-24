package compania.productos;

public class PropiedadInmobiliaria {
    protected String direccion;
    protected double precio;
    protected double area;
    public PropiedadInmobiliaria(String direccion, double precio, double area) {
        this.direccion = direccion;
        this.precio = precio;
        this.area = area;
    }
    public void mostrarInformacion() {
        System.out.println("Dirección: " + direccion);
        System.out.println("Precio: $" + precio);
        System.out.println("Área: " + area + " m²");
    }
}