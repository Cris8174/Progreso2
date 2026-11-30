package Herencia.Casa.Archivo;

public class ArchivoImagen extends Archivo {
    private String resolucion;

    public ArchivoImagen(String nombre, double tamanoMB, String resolucion) {
        super(nombre, tamanoMB);
        this.resolucion = resolucion;
    }

    @Override
    public double calcularEspacioProcesado() {
        return getTamanoMB() * 0.6;
    }

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() +
                "\nTipo: Imagen" +
                "\nResolución: " + resolucion +
                "\nEspacio procesado: " + calcularEspacioProcesado() + " MB";
    }
}
