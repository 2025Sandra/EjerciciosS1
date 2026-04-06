
package Controlador;

import Modelo.Producto;
import java.util.ArrayList;

public class ProductoController {

    private ArrayList<Producto> lista = new ArrayList<>();

    public void agregarProducto(Producto p) {
        lista.add(p);
    }

    public void listarProductos() {
        for (Producto p : lista) {
            System.out.println(p.getId() + " - " + p.getNombre() +
                    " - " + p.getPrecio() + " - " + p.getStock());
        }
    }

    public Producto buscarProductoPorId(int id) {
        for (Producto p : lista) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }
} 

