package Herencia.Guiados;

import java.util.ArrayList;

public class SistemaUsuarios {
    private ArrayList<Usuario> usuarios;

    public SistemaUsuarios() {
        usuarios = new ArrayList<>();
    }

    public void agregarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public Usuario buscarUsuario(String username) {
        for (Usuario u : usuarios) {
            if (u.getUsername().equals(username)) {
                return u;
            }
        }
        return null;
    }

    public boolean eliminarUsuario(String username) {
        Usuario encontrado = buscarUsuario(username);
        if (encontrado != null) {
            usuarios.remove(encontrado);
            return true;
        }
        return false;
    }

    public String mostrarUsuarios() {
        String lista = "";
        for (Usuario u : usuarios) {
            lista += u.mostrarInformacion() + "\n";
        }
        return lista;
    }
}
