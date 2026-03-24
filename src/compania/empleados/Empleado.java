package compania.empleados;
 //role = cargo
public class Empleado {
    protected String nombre;
    protected double salario;

    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    public String getNombre() {
        return nombre;
    }

    public double getSalario() {
        return salario;
    }

    // Método que puede ser sobrescrito
    public void calcularSalario() {
        System.out.println("El bono estándar es del 5%: " + (salario * 0.05));
    }

    public void calcularSalario(double porcentajeExtra) {
        System.out.println("El bono personalizado es: " + (salario * porcentajeExtra));
    }
}
