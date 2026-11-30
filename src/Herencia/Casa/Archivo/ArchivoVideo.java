package Herencia.Casa.Archivo;

public class ArchivoVideo extends Archivo {
    private int duracionSegundos;

    public ArchivoVideo(String nombre, double tamanoMB, int duracionSegundos) {
        super(nombre, tamanoMB);
        this.duracionSegundos = duracionSegundos;
    }

    @Override
    public double calcularEspacioProcesado() {
        return getTamanoMB() * 1.2;
    }

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() +
                "\nTipo: Video" +
                "\nDuración: " + duracionSegundos + " s" +
                "\nEspacio procesado: " + calcularEspacioProcesado() + " MB";
    }
}
