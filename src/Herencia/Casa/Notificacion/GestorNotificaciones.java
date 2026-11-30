package Herencia.Casa.Notificacion;

import java.util.ArrayList;

public class GestorNotificaciones {
    private ArrayList<Notificacion> notificaciones;

    public GestorNotificaciones() {
        notificaciones = new ArrayList<>();
    }

    public void agregarNotificacion(Notificacion notificacion) {
        notificaciones.add(notificacion);
    }

    public String listarNotificaciones() {
        String lista = "";
        for (Notificacion n : notificaciones) {
            lista += n.generarMensaje() + "\n";
        }
        return lista;
    }
}
