package Taller;

public class Caso2_Persona {
	
	    // Atributos privados (encapsulamiento básico)
	    private String nombre;
	    private int edad;

	    // Constructor
	    public Caso2_Persona(String nombre, int edad) {
	        this.nombre = nombre;
	        this.edad = edad;
	    }

	    // Método mostrarDatos()
	    public void mostrarDatos() {
	        System.out.println("Nombre: " + nombre);
	        System.out.println("Edad: " + edad);
	    }

	    // Getters y Setters opcionales
	    public String getNombre() {
	        return nombre;
	    }

	    public void setNombre(String nombre) {
	        this.nombre = nombre;
	    }

	    public int getEdad() {
	        return edad;
	    }

	    public void setEdad(int edad) {
	        this.edad = edad;
	    }

}
