package ArrayList.Casa.Commit;

import java.util.ArrayList;

public class Repositorio {
    private String nombre;
    private ArrayList<Commit> commits;

    public Repositorio(String nombre) {
        this.nombre = nombre;
        commits = new ArrayList<>();
    }

    public boolean registrarCommit(String codigo, String autor, String descripcion) {
        if (buscarPorCodigo(codigo) != null) {
            return false;
        }
        commits.add(new Commit(codigo, autor, descripcion));
        return true;
    }

    public boolean eliminarUltimoCommit() {
        if (!commits.isEmpty()) {
            commits.remove(commits.size() - 1);
            return true;
        }
        return false;
    }

    public Commit buscarPorCodigo(String codigo) {
        for (Commit c : commits) {
            if (c.getCodigo().equals(codigo)) {
                return c;
            }
        }
        return null;
    }

    public int contarPorAutor(String autor) {
        int contador = 0;
        for (Commit c : commits) {
            if (c.getAutor().equals(autor)) {
                contador++;
            }
        }
        return contador;
    }

    public String mostrarHistorial() {
        String historial = "\nRepositorio: " + nombre;
        for (Commit c : commits) {
            historial += c.mostrarInformacion() + "\n";
        }
        return historial;
    }
}
