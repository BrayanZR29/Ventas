import compania.empleados.*;
import compania.productos.*;
import compania.productos.servicios.*;
public class Principal {
    public static void main(String[] args) {
        // Empleados
        Empleado emp01 = new Empleado("Carlos", 2000);
        emp01.calcularSalario();
        emp01.calcularSalario(0.08);
        Gerente emp02 = new Gerente("Ana", 5000, 100000);
        emp02.calcularSalario();
        emp02.calcularSalario(0.15);
        emp02.calcularSalario("excelente");
        Vendedor emp03 = new Vendedor("Luis", 3000, 15000);
        emp03.calcularSalario();
        Asesor emp04 = new Asesor("Maria", 2500, 20);
        emp04.calcularSalario();
        System.out.println("\n--- Propiedades ---");
        // Propiedades
        Apartamento apt = new Apartamento("Av. Principal 101", 150000, 85, 5, true);
        apt.mostrarInformacion();
        System.out.println();
        Casa casa = new Casa("Calle San Miguel 45", 250000, 120, 4, true);
        casa.mostrarInformacion();
        System.out.println();
        Hectareas terreno = new Hectareas("Zona Rural Km 10", 50000, 10000, true);
        terreno.mostrarInformacion();
        System.out.println("\n--- Reportes ---");
        Reporte.generarReporteEmpleado(emp02);
        Reporte.generarReportePropiedad(apt);
    }
}