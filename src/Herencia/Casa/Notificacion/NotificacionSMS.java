package Herencia.Casa.Notificacion;

public class NotificacionSMS extends Notificacion {
    private String numeroTelefono;

    public NotificacionSMS(String destinatario, String mensaje, String numeroTelefono) {
        super(destinatario, mensaje);
        this.numeroTelefono = numeroTelefono;
    }

    @Override
    public String generarMensaje() {
        return "[SMS] Número: " + numeroTelefono + " | Para: " + getDestinatario() + " | Mensaje: " + getMensaje();
    }
}
