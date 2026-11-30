package Arreglos.Guiados;

public class Main {
    public static void main(String[] args) {
        Modulo[] modulos = new Modulo[5];
        modulos[0] = new Modulo("Autenticación", "Java", 100, true);
        modulos[1] = new Modulo("Inventario", "Java", 75, false);
        modulos[2] = new Modulo("Facturación", "Java", 100, true);
        modulos[3] = new Modulo("Reportes", "Python", 40, false);
        modulos[4] = new Modulo("Notificaciones", "JavaScript", 20, false);

        AnalizadorProyecto analizador = new AnalizadorProyecto(modulos);

        System.out.println(analizador.listarModulos());
        System.out.println("Terminados: " + analizador.contarTerminados());
        System.out.println("Promedio: " + analizador.calcularProgresoPromedio() + "%");

        Modulo encontrado = analizador.buscarModulo("Autenticación");
        if (encontrado != null) {
            System.out.println(encontrado.mostrarInformacion());
        } else {
            System.out.println("\nNo encontrado.");
        }

        Modulo noEncontrado = analizador.buscarModulo("Pagos");
        if (noEncontrado != null) {
            System.out.println(noEncontrado.mostrarInformacion());
        } else {
            System.out.println("\nNo encontrado.");
        }

        Modulo menor = analizador.obtenerMenorProgreso();
        if (menor != null) {
            System.out.println(menor.mostrarInformacion());
        }
    }
}
