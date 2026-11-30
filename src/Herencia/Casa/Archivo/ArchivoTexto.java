package Herencia.Casa.Archivo;

public class ArchivoTexto extends Archivo {
    private String codificacion;

    public ArchivoTexto(String nombre, double tamanoMB, String codificacion) {
        super(nombre, tamanoMB);
        this.codificacion = codificacion;
    }

    @Override
    public double calcularEspacioProcesado() {
        return getTamanoMB() * 0.8;
    }

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() +
                "\nTipo: Texto" +
                "\nCodificación: " + codificacion +
                "\nEspacio procesado: " + calcularEspacioProcesado() + " MB";
    }
}
