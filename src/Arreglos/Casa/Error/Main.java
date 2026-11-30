package Arreglos.Casa.Error;

public class Main {
    public static void main(String[] args) {
        ErrorSoftware[] errores = new ErrorSoftware[7];
        errores[0] = new ErrorSoftware("E01", "Fallo en conexión BD", "ALTA", true);
        errores[1] = new ErrorSoftware("E02", "Error al guardar formulario", "ALTA", false);
        errores[2] = new ErrorSoftware("E03", "Texto desalineado", "BAJA", false);
        errores[3] = new ErrorSoftware("E04", "Cálculo de IVA incorrecto", "MEDIA", false);
        errores[4] = new ErrorSoftware("E05", "Cierre inesperado al imprimir", "ALTA", false);
        errores[5] = new ErrorSoftware("E06", "Icono faltante", "BAJA", true);
        errores[6] = new ErrorSoftware("E07", "Filtro lento", "MEDIA", true);

        AnalizadorError analizador = new AnalizadorError(errores);

        System.out.println("Pendientes: " + analizador.contarPendientes());
        System.out.println("Errores ALTA: " + analizador.contarPorSeveridad("ALTA"));
        System.out.println(analizador.listarPorSeveridad("ALTA"));

        ErrorSoftware encontrado = analizador.buscarPorCodigo("E04");
        if (encontrado != null) {
            System.out.println(encontrado.mostrarInformacion());
        } else {
            System.out.println("\nNo encontrado.");
        }

        ErrorSoftware noEncontrado = analizador.buscarPorCodigo("E99");
        if (noEncontrado != null) {
            System.out.println(noEncontrado.mostrarInformacion());
        } else {
            System.out.println("\nNo encontrado.");
        }

        ErrorSoftware primerAlta = analizador.obtenerPrimerPendienteAlta();
        if (primerAlta != null) {
            System.out.println(primerAlta.mostrarInformacion());
        }
    }
}
