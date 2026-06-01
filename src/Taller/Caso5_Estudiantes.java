package Taller;
import java.util.ArrayList;


public class Caso5_Estudiantes {
	private ArrayList<String> estudiantes;

    // Constructor
    public Caso5_Estudiantes() {
        estudiantes = new ArrayList<>();
    }

    // Método para agregar estudiante con validación y manejo de errores
    public void agregarEstudiante(String nombre) {
        try {
            if (nombre == null || nombre.trim().isEmpty()) {
                throw new IllegalArgumentException("El nombre no puede estar vacío.");
            }
            // Validar que solo tenga letras y espacios
            if (!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
                throw new IllegalArgumentException("El nombre debe contener solo letras.");
            }

            estudiantes.add(nombre);
            System.out.println("Estudiante agregado: " + nombre);
        } catch (Exception e) {
            System.out.println("Error al agregar estudiante: " + e.getMessage());
        }
    }

    // Método para mostrar lista completa
    public void mostrarEstudiantes() {
        System.out.println("\nLista de estudiantes:");
        for (String est : estudiantes) {
            System.out.println("- " + est);
        }
    }
	
}
