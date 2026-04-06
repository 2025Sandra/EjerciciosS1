
package trabajos1;

import Modelo.Producto;
import Controlador.ProductoController;
import Modelo.Usuario;
import Controlador.UsuarioController;
import Modelo.Libro;
import Controlador.LibroController;

public class TrabajoS1 {
    
    public static void main(String[] args) {
        ProductoController pc = new ProductoController();
        /*Productos a agregar*/
        pc.agregarProducto(new Producto(1, "Laptop", 1800, 10));
        pc.agregarProducto(new Producto(2, "Mouse", 50, 100));
        /*Listado Productos*/
        pc.listarProductos();
        
        UsuarioController uc = new UsuarioController();

uc.agregarUsuario(new Usuario(1, "Ana", "ana@gmail.com"));
uc.agregarUsuario(new Usuario(2, "Luis", "luis@gmail.com"));
uc.agregarUsuario(new Usuario(3, "Jorge", "jorge@gmail.com"));
uc.agregarUsuario(new Usuario(4, "Daniel", "daniel@gmail.com"));

uc.listarUsuarios();

uc.actualizarEmail(1, "nuevo@gmail.com");
uc.eliminarUsuario(2);

System.out.println("Después de cambios:");
uc.listarUsuarios();
    }
    {
LibroController lc = new LibroController();

lc.agregarLibro(new Libro("001", "Java Básico", "Juan", true));
lc.agregarLibro(new Libro("002", "POO Avanzado", "Pedro", true));
lc.agregarLibro(new Libro("003", "Java Intermedio", "Luis", true));
lc.agregarLibro(new Libro("004", "Java Avanzado", "Jorge", true));
lc.agregarLibro(new Libro("005", "Clean Code", "Rodrigo", true));

lc.listarLibros();

lc.prestarLibro("001");

System.out.println("Después de prestar:");
lc.listarLibros();

lc.devolverLibro("001");

System.out.println("Después de devolver:");
lc.listarLibros();
    }
}
  
    

