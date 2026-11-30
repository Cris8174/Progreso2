package ArrayList.Casa.Tarea;

import java.util.ArrayList;

public class Sprint {
    private String nombre;
    private ArrayList<Tarea> tareas;

    public Sprint(String nombre) {
        this.nombre = nombre;
        tareas = new ArrayList<>();
    }

    public boolean crearTarea(String codigo, String titulo, double horas) {
        if (buscarTarea(codigo) != null) {
            return false;
        }
        tareas.add(new Tarea(codigo, titulo, horas));
        return true;
    }

    public Tarea buscarTarea(String codigo) {
        for (Tarea t : tareas) {
            if (t.getCodigo().equals(codigo)) {
                return t;
            }
        }
        return null;
    }

    public boolean completarTarea(String codigo) {
        Tarea encontrada = buscarTarea(codigo);
        if (encontrada != null) {
            encontrada.setCompletada(true);
            return true;
        }
        return false;
    }

    public int contarCompletadas() {
        int contador = 0;
        for (Tarea t : tareas) {
            if (t.isCompletada()) {
                contador++;
            }
        }
        return contador;
    }

    public double calcularHorasPendientes() {
        double total = 0;
        for (Tarea t : tareas) {
            if (!t.isCompletada()) {
                total += t.getHoras();
            }
        }
        return total;
    }

    public String mostrarTareas() {
        String lista = "\nSprint: " + nombre;
        for (Tarea t : tareas) {
            lista += t.mostrarInformacion() + "\n";
        }
        return lista;
    }
}
