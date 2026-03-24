package compania.empleados;

public class Asesor extends Empleado {
    private int clientesAtendidos;
    public Asesor(String nombre, double salario, int clientesAtendidos) {
        super(nombre, salario);
        this.clientesAtendidos = clientesAtendidos;
    }
    @Override
    public void calcularSalario() {
        double bono = super.salario * 0.06;
        System.out.println("Bono de asesor (6%): " + bono);
    }
}