package Herencia.Guiados;

public class Administrador extends Usuario {
    private String nivelAdministracion;

    public Administrador(String username, String correo) {
        super(username, correo);
        this.nivelAdministracion = "Total";
    }

    @Override
    public String obtenerPermisos() {
        return "Gestionar usuarios, configurar sistema y auditoría";
    }

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() +
                "\nTipo: Administrador" +
                "\nNivel: " + nivelAdministracion +
                "\nPermisos: " + obtenerPermisos();
    }
}
