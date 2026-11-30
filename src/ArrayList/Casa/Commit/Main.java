package ArrayList.Casa.Commit;

public class Main {
    public static void main(String[] args) {
        Repositorio repo = new Repositorio("ProyectoFinal");

        repo.registrarCommit("C01", "Ana", "Estructura inicial");
        repo.registrarCommit("C02", "Luis", "Modelo de usuarios");
        repo.registrarCommit("C03", "Ana", "Validación de login");
        repo.registrarCommit("C04", "Carlos", "Conexión BD");
        repo.registrarCommit("C05", "Ana", "Corrección de errores");
        repo.registrarCommit("C06", "Luis", "Interfaz principal");
        repo.registrarCommit("C02", "Carlos", "Commit duplicado");

        System.out.println(repo.mostrarHistorial());
        System.out.println("Commits de Ana: " + repo.contarPorAutor("Ana"));

        Commit encontrado = repo.buscarPorCodigo("C04");
        if (encontrado != null) {
            System.out.println(encontrado.mostrarInformacion());
        } else {
            System.out.println("\nNo encontrado.");
        }

        Commit noEncontrado = repo.buscarPorCodigo("C99");
        if (noEncontrado != null) {
            System.out.println(noEncontrado.mostrarInformacion());
        } else {
            System.out.println("\nNo encontrado.");
        }

        System.out.println("\nÚltimo eliminado: " + repo.eliminarUltimoCommit());
        System.out.println(repo.mostrarHistorial());
    }
}
