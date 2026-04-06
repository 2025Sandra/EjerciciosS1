
package Controlador;

import Modelo.Usuario;
import java.util.ArrayList;

public class UsuarioController {
  private ArrayList<Usuario> lista = new ArrayList<>();

    public void agregarUsuario(Usuario u) {
        lista.add(u);
    }

    public void listarUsuarios() {
        for (Usuario u : lista) {
            System.out.println(u.getId() + " - " + u.getNombre() + " - " + u.getEmail());
        }
    }

    public void actualizarEmail(int id, String nuevoEmail) {
        for (Usuario u : lista) {
            if (u.getId() == id) {
                u.setEmail(nuevoEmail);
            }
        }
    }

    public void eliminarUsuario(int id) {
        lista.removeIf(u -> u.getId() == id);
    }
}
