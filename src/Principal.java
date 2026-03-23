import compania.empleados.Empleado;
import compania.empleados.Gerente;

public class Principal {
    public static void main(String[] args) {
        Empleado emp01 = new Empleado("Carlos", 2000);
        emp01.calcularSalario();
        emp01.calcularSalario(0.08);

        Gerente emp02 = new Gerente("Ana", 5000, 100000);
        emp02.calcularSalario();
        emp02.calcularSalario(0.15);
        emp02.calcularSalario("excelente");

    }
}