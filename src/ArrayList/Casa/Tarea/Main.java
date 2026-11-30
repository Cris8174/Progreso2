package ArrayList.Casa.Tarea;

public class Main {
    public static void main(String[] args) {
        Sprint sprint = new Sprint("Sprint 1");

        sprint.crearTarea("T01", "Configurar proyecto", 3);
        sprint.crearTarea("T02", "Crear base de datos", 6);
        sprint.crearTarea("T03", "Módulo de login", 8);
        sprint.crearTarea("T04", "Reportes", 5);
        sprint.crearTarea("T05", "Pruebas finales", 4);
        sprint.crearTarea("T01", "Duplicada", 2);

        sprint.completarTarea("T01");
        sprint.completarTarea("T02");

        System.out.println(sprint.mostrarTareas());
        System.out.println("Completadas: " + sprint.contarCompletadas());
        System.out.println("Horas pendientes: " + sprint.calcularHorasPendientes());

        Tarea encontrada = sprint.buscarTarea("T03");
        if (encontrada != null) {
            System.out.println(encontrada.mostrarInformacion());
        } else {
            System.out.println("\nNo encontrada.");
        }

        Tarea noEncontrada = sprint.buscarTarea("T99");
        if (noEncontrada != null) {
            System.out.println(noEncontrada.mostrarInformacion());
        } else {
            System.out.println("\nNo encontrada.");
        }
    }
}
