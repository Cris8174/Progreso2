package Herencia.Casa.Empleado;

public class Tester extends Empleado {
    private String tipoPruebas;

    public Tester(String identificacion, String nombre, double salarioBase, String tipoPruebas) {
        super(identificacion, nombre, salarioBase);
        this.tipoPruebas = tipoPruebas;
    }

    @Override
    public double calcularBono() {
        return getSalarioBase() * 0.10;
    }

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() +
                "\nCargo: Tester" +
                "\nTipo de pruebas: " + tipoPruebas +
                "\nBono: " + calcularBono();
    }
}
