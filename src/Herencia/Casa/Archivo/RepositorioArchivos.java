package Herencia.Casa.Archivo;

import java.util.ArrayList;

public class RepositorioArchivos {
    private ArrayList<Archivo> archivos;

    public RepositorioArchivos() {
        archivos = new ArrayList<>();
    }

    public void agregarArchivo(Archivo archivo) {
        archivos.add(archivo);
    }

    public String mostrarArchivos() {
        String lista = "";
        for (Archivo a : archivos) {
            lista += a.mostrarInformacion() + "\n";
        }
        return lista;
    }

    public double calcularEspacioTotalProcesado() {
        double total = 0;
        for (Archivo a : archivos) {
            total += a.calcularEspacioProcesado();
        }
        return total;
    }
}
