package Ejercicio1;
public class Main {
    public static void main(String[] args) {
    ColeccionDeEstudiantes coleccion = new ColeccionDeEstudiantes();

    //Agregar estudiantes
    coleccion.agregarEstudiante(new Estudiante("Juan", 20, 8.5));
    coleccion.agregarEstudiante(new Estudiante("Ana", 22, 9.0));
    
    //Listar estudiantes
    coleccion.listarEstudiantes();
    
    //Modificar estudiante
    coleccion.modificarEstudiante("Juan", "Juan Disalvo", 22, 9.2);
    coleccion.listarEstudiantes();

    //Eliminar estudiante
    coleccion.eliminarEstudiante("Ana");
    coleccion.listarEstudiantes();
}
}