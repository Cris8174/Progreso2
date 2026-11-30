package Herencia.Casa.Notificacion;

public class Main {
    public static void main(String[] args) {
        Notificacion n1 = new NotificacionEmail("ana@demo.com", "Su reporte está listo", "Reporte mensual");
        Notificacion n2 = new NotificacionSMS("Luis", "Código de verificación: 4589", "0991234567");
        Notificacion n3 = new NotificacionPush("Sofía", "Tienes una nueva tarea asignada", "AppProyectos");
        Notificacion n4 = new NotificacionSlack("Carlos", "Despliegue completado", "desarrollo");

        GestorNotificaciones gestor = new GestorNotificaciones();
        gestor.agregarNotificacion(n1);
        gestor.agregarNotificacion(n2);
        gestor.agregarNotificacion(n3);
        gestor.agregarNotificacion(n4);

        System.out.println(gestor.listarNotificaciones());
    }
}
