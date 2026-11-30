package Herencia.Casa.Archivo;

public class ArchivoAudio extends Archivo {
    private int bitrate;

    public ArchivoAudio(String nombre, double tamanoMB, int bitrate) {
        super(nombre, tamanoMB);
        this.bitrate = bitrate;
    }

    @Override
    public double calcularEspacioProcesado() {
        return getTamanoMB() * 0.7;
    }

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() +
                "\nTipo: Audio" +
                "\nBitrate: " + bitrate + " kbps" +
                "\nEspacio procesado: " + calcularEspacioProcesado() + " MB";
    }
}
