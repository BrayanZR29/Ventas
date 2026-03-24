package compania.productos;

import compania.empleados.Empleado;
public class Reporte {

    public static void generarReporteEmpleado(Empleado emp) {
        System.out.println("=== REPORTE DE EMPLEADO ===");
        System.out.println("Nombre: " + emp.getNombre());
        System.out.println("Salario: $" + emp.getSalario());
        System.out.println("============================");
    }
    public static void generarReportePropiedad(PropiedadInmobiliaria prop) {
        System.out.println("=== REPORTE DE PROPIEDAD ===");
        prop.mostrarInformacion();
        System.out.println("===========================");
    }
}