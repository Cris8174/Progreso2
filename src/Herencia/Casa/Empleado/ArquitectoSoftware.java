package Herencia.Casa.Empleado;

public class ArquitectoSoftware extends Empleado {
    private int proyectosACargo;

    public ArquitectoSoftware(String identificacion, String nombre, double salarioBase, int proyectosACargo) {
        super(identificacion, nombre, salarioBase);
        this.proyectosACargo = proyectosACargo;
    }

    @Override
    public double calcularBono() {
        return getSalarioBase() * 0.20;
    }

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() +
                "\nCargo: Arquitecto de Software" +
                "\nProyectos a cargo: " + proyectosACargo +
                "\nBono: " + calcularBono();
    }
}
