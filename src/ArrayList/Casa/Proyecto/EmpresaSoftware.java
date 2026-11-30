package ArrayList.Casa.Proyecto;

import java.util.ArrayList;

public class EmpresaSoftware {
    private String nombre;
    private ArrayList<Proyecto> proyectos;

    public EmpresaSoftware(String nombre) {
        this.nombre = nombre;
        proyectos = new ArrayList<>();
    }

    public void agregarProyecto(Proyecto proyecto) {
        proyectos.add(proyecto);
    }

    public Proyecto buscarProyecto(String codigo) {
        for (Proyecto p : proyectos) {
            if (p.getCodigo().equals(codigo)) {
                return p;
            }
        }
        return null;
    }

    public boolean eliminarProyecto(String codigo) {
        Proyecto encontrado = buscarProyecto(codigo);
        if (encontrado != null) {
            proyectos.remove(encontrado);
            return true;
        }
        return false;
    }

    public double calcularPresupuestoTotal() {
        double total = 0;
        for (Proyecto p : proyectos) {
            total += p.getPresupuesto();
        }
        return total;
    }

    public String mostrarProyectos() {
        String lista = "\nEmpresa: " + nombre;
        for (Proyecto p : proyectos) {
            lista += p.mostrarInformacion() + "\n";
        }
        return lista;
    }

    public Proyecto obtenerProyectoMayorPresupuesto() {
        Proyecto mayor = null;
        for (Proyecto p : proyectos) {
            if (mayor == null || p.getPresupuesto() > mayor.getPresupuesto()) {
                mayor = p;
            }
        }
        return mayor;
    }
}