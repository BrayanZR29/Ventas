package compania.empleados;

public class Gerente extends Empleado {
    private double presupuesto;

    public Gerente(String nombre, double salario, double presupuesto) {
        super(nombre, salario);
        this.presupuesto = presupuesto;
    }

    // Sobrescritura: redefinimos el cálculo de bono
    @Override
    public void calcularSalario() {
        System.out.println("El bono del gerente es del 10%: " + (super.salario * 0.10));
    }

    public void calcularSalario(String desempeño) {
        if (desempeño.equals("excelente")) {
            System.out.println("El bono por desempeño excelente es del 20%");
        } else if (desempeño.equals("bueno")) {
            System.out.println("El bono por desempeño bueno es del 12%");
        } else {
            System.out.println("El bono mínimo es del 5%");
        }
    }
}