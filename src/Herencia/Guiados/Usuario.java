package Herencia.Guiados;

public class Usuario {
    private String username;
    private String correo;

    public Usuario(String username, String correo) {
        this.username = username;
        this.correo = correo;
    }

    public String getUsername() {
        return username;
    }

    public String obtenerPermisos() {
        return "Permisos básicos de lectura";
    }

    public String mostrarInformacion() {
        return "\nUsername: " + username +
                "\nCorreo: " + correo;
    }
}
