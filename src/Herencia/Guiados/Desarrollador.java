package Herencia.Guiados;

public class Desarrollador extends Usuario {
    private String lenguajePrincipal;

    public Desarrollador(String username, String correo) {
        super(username, correo);
        this.lenguajePrincipal = "Java";
    }

    @Override
    public String obtenerPermisos() {
        return "Subir código, gestionar repositorios y ejecutar pruebas";
    }

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() +
                "\nTipo: Desarrollador" +
                "\nLenguaje: " + lenguajePrincipal +
                "\nPermisos: " + obtenerPermisos();
    }
}
