
package Controlador;

import Modelo.Libro;
import java.util.ArrayList;

public class LibroController {
    private ArrayList<Libro> lista = new ArrayList<>();

    public void agregarLibro(Libro l) {
        lista.add(l);
    }

    public void listarLibros() {
        for (Libro l : lista) {
            System.out.println(l.getTitulo() + " - " +
                    (l.isDisponible() ? "Disponible" : "Prestado"));
        }
    }

    public void prestarLibro(String isbn) {
        for (Libro l : lista) {
            if (l.getIsbn().equals(isbn) && l.isDisponible()) {
                l.setDisponible(false);
            }
        }
    }

    public void devolverLibro(String isbn) {
        for (Libro l : lista) {
            if (l.getIsbn().equals(isbn)) {
                l.setDisponible(true);
            }
        }
    }
}