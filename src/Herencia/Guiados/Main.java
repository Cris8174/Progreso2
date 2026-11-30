package Herencia.Guiados;

public class Main {
    public static void main(String[] args) {
        Usuario u1 = new Administrador("admin1", "admin@demo.com");
        Usuario u2 = new Desarrollador("dev1", "dev@demo.com");
        Usuario u3 = new Cliente("cliente1", "cliente@demo.com");
        Usuario u4 = new Soporte("soporte1", "soporte@demo.com");

        SistemaUsuarios sistema = new SistemaUsuarios();
        sistema.agregarUsuario(u1);
        sistema.agregarUsuario(u2);
        sistema.agregarUsuario(u3);
        sistema.agregarUsuario(u4);

        System.out.println(sistema.mostrarUsuarios());

        Usuario encontrado = sistema.buscarUsuario("dev1");
        if (encontrado != null) {
            System.out.println(encontrado.mostrarInformacion());
        } else {
            System.out.println("\nNo encontrado.");
        }

        Usuario noEncontrado = sistema.buscarUsuario("invitado");
        if (noEncontrado != null) {
            System.out.println(noEncontrado.mostrarInformacion());
        } else {
            System.out.println("\nNo encontrado.");
        }

        System.out.println("\nEliminado: " + sistema.eliminarUsuario("cliente1"));
        System.out.println(sistema.mostrarUsuarios());
    }
}
