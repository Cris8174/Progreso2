package Herencia.Casa.Archivo;

public class Main {
    public static void main(String[] args) {
        Archivo a1 = new ArchivoTexto("notas.txt", 2, "UTF-8");
        Archivo a2 = new ArchivoTexto("manual.txt", 5, "ASCII");
        Archivo a3 = new ArchivoImagen("logo.png", 4, "1920x1080");
        Archivo a4 = new ArchivoImagen("foto.jpg", 6, "1280x720");
        Archivo a5 = new ArchivoVideo("demo.mp4", 50, 120);
        Archivo a6 = new ArchivoVideo("tutorial.mp4", 80, 300);
        Archivo a7 = new ArchivoAudio("intro.mp3", 10, 320);

        RepositorioArchivos repo = new RepositorioArchivos();
        repo.agregarArchivo(a1);
        repo.agregarArchivo(a2);
        repo.agregarArchivo(a3);
        repo.agregarArchivo(a4);
        repo.agregarArchivo(a5);
        repo.agregarArchivo(a6);
        repo.agregarArchivo(a7);

        System.out.println(repo.mostrarArchivos());
        System.out.println("Espacio total procesado: " + repo.calcularEspacioTotalProcesado() + " MB");
    }
}
