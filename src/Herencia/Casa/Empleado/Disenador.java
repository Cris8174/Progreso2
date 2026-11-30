package Herencia.Casa.Empleado;

public class Disenador extends Empleado {
    private String herramienta;

    public Disenador(String identificacion, String nombre, double salarioBase, String herramienta) {
        super(identificacion, nombre, salarioBase);
        this.herramienta = herramienta;
    }

    @Override
    public double calcularBono() {
        return getSalarioBase() * 0.12;
    }

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() +
                "\nCargo: Diseñador" +
                "\nHerramienta: " + herramienta +
                "\nBono: " + calcularBono();
    }
}
