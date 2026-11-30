package Herencia.Guiados;

public class Soporte extends Usuario {
    private String turno;

    public Soporte(String username, String correo) {
        super(username, correo);
        this.turno = "Matutino";
    }

    @Override
    public String obtenerPermisos() {
        return "Atender tickets y reiniciar credenciales";
    }

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() +
                "\nTipo: Soporte" +
                "\nTurno: " + turno +
                "\nPermisos: " + obtenerPermisos();
    }
}