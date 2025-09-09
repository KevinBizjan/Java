package Ejercicio1;
public class ColeccionDeEstudiantes {
    private Estudiante[] estudiantes = new Estudiante[5];
    private int contador = 0;

    // Método para agregar un estudiante
    public void agregarEstudiante(Estudiante e) {
        if (contador < estudiantes.length) {
            estudiantes[contador] = e;
            contador++;
        } else {
            System.out.println("Capacidad máxima alcanzada.");
        }
    }

    // Método para mostrar todos los estudiantes
    public void listarEstudiantes() {
        System.out.println("Lista de Estudiantes:");
        for (int i = 0; i < contador; i++) {
            System.out.println(estudiantes[i].mostrarInfo());
        }
    }

    // Método para modificar estudiante por nombre
    public void modificarEstudiante(String nombre, String nuevoNombre, int nuevaEdad, double nuevoPromedio) {
        for (int i = 0; i < contador; i++) {
            if (estudiantes[i].getNombre().equalsIgnoreCase(nombre)) {
                estudiantes[i].setNombre(nuevoNombre);
                estudiantes[i].setEdad(nuevaEdad);
                estudiantes[i].setPromedio(nuevoPromedio);
                System.out.println("Estudiante modificado.");
                return;
            }
        }
        System.out.println("Estudiante no encontrado.");
    }

    // Método para eliminar estudiante por nombre
    public void eliminarEstudiante(String nombre) {
        for (int i = 0; i < contador; i++) {
            if (estudiantes[i].getNombre().equalsIgnoreCase(nombre)) {
                for (int j = i; j < contador - 1; j++) {
                    estudiantes[j] = estudiantes[j + 1];
                }
                estudiantes[--contador] = null;
                System.out.println("Estudiante eliminado.");
                return;
            }
        }
        System.out.println("Estudiante no encontrado.");
    }
}
