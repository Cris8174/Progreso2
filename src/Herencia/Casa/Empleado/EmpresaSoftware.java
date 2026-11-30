package Herencia.Casa.Empleado;

import java.util.ArrayList;

public class EmpresaSoftware {
    private ArrayList<Empleado> empleados;

    public EmpresaSoftware() {
        empleados = new ArrayList<>();
    }

    public void agregarEmpleado(Empleado empleado) {
        empleados.add(empleado);
    }

    public String mostrarEmpleados() {
        String lista = "";
        for (Empleado e : empleados) {
            lista += e.mostrarInformacion() + "\n";
        }
        return lista;
    }

    public double calcularTotalBonos() {
        double total = 0;
        for (Empleado e : empleados) {
            total += e.calcularBono();
        }
        return total;
    }
}
