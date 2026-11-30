package Herencia.Casa.Notificacion;

public class NotificacionSlack extends Notificacion {
    private String canal;

    public NotificacionSlack(String destinatario, String mensaje, String canal) {
        super(destinatario, mensaje);
        this.canal = canal;
    }

    @Override
    public String generarMensaje() {
        return "[SLACK] Canal: #" + canal + " | Para: " + getDestinatario() + " | Mensaje: " + getMensaje();
    }
}
