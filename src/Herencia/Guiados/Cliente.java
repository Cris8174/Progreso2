package Herencia.Guiados;

public class Cliente extends Usuario {
    private String tipoPlan;

    public Cliente(String username, String correo) {
        super(username, correo);
        this.tipoPlan = "Estándar";
    }

    @Override
    public String obtenerPermisos() {
        return "Consultar servicios y generar solicitudes";
    }

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() +
                "\nTipo: Cliente" +
                "\nPlan: " + tipoPlan +
                "\nPermisos: " + obtenerPermisos();
    }
}
