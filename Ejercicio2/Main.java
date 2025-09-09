package Ejercicio2;

public class Main {
    public static void main(String[] args) {
        Inventario inventario = new Inventario();

        //agregar productos
        inventario.agregarProducto(new Productos("Laptop", 101, 1500.00));
        inventario.agregarProducto(new Productos("Smartphone", 102, 800.00));
        inventario.listarProductos();
        inventario.listarProductos();

        //buscar producto
        Productos p = inventario.buscarProducto(101);
        if (p != null) {
            System.out.println("Producto encontrado: " + p.getNombre() + ", Precio: " + p.getPrecio());
        } else {
            System.out.println("Producto no encontrado.");
        }

        //modificar precio
        inventario.modificarPrecio(102, 750.00);
        inventario.listarProductos();

        //eliminar producto
        inventario.eliminarProducto(101);  
        inventario.listarProductos();
    }
}
