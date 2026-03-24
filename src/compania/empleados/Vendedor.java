package compania.empleados;

public class Vendedor extends Empleado {
    private double ventasRealizadas;
    public Vendedor(String nombre, double salario, double ventasRealizadas) {
        super(nombre, salario);
        this.ventasRealizadas = ventasRealizadas;
    }
    @Override
    public void calcularSalario() {
        double bono = super.salario * 0.08;
        System.out.println("Bono de vendedor (8%): " + bono);
    }
}