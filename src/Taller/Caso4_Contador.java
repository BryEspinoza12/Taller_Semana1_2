package Taller;

public class Caso4_Contador {
	 // Variable estática compartida por todos los objetos
    private static int contador = 0;

    // Constructor: cada vez que se crea un objeto, incrementa el contador
    public Caso4_Contador() {
        contador++;
    }

    // Método estático para mostrar cuántos objetos se han creado
    public static void mostrarContador() {
        System.out.println("Se han creado " + contador + " objetos.");
    }
	
	
}
