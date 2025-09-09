package Ejercicio2;

public class Inventario {
    private final Productos[] productos = new Productos[5];
    private int contador = 0;

    // Método para agregar un producto
    public void agregarProducto(Productos p) {
        if (contador < productos.length) {
            productos[contador] = p;
            contador++;
        } else {
            System.out.println("Capacidad máxima alcanzada.");
        }
    }

    //Buscar producto por código
    public Productos buscarProducto(int codigo) {
        for (int i = 0; i < contador; i++) {
            if (productos[i].getCodigo() == codigo) {
                return productos[i];
            }
        }
        return null; // No encontrado
    }

    //modificar su precio
    public void modificarPrecio(int codigo, double nuevoPrecio) {
        Productos p = buscarProducto(codigo);
        if (p != null) {
            p.setPrecio(nuevoPrecio);
            System.out.println("Precio modificado.");
        } else {
            System.out.println("Producto no encontrado.");
        }
    }

    //eliminar producto por código
    public void eliminarProducto(int codigo) {
        for (int i = 0; i < contador; i++) {
            if (productos[i].getCodigo() == codigo) {
                for (int j = i; j < contador - 1; j++) {
                    productos[j] = productos[j + 1];
                }
                productos[--contador] = null;
                System.out.println("Producto eliminado.");
                return;
            }
        }
        System.out.println("Producto no encontrado.");
    }

    //mostrar listado de productos
    public void listarProductos() {
        System.out.println("Lista de Productos:");
        for (int i = 0; i < contador; i++) {
            System.out.println("Nombre: " + productos[i].getNombre() + ", Código: " + productos[i].getCodigo() + ", Precio: " + productos[i].getPrecio());
        }
    }

}
