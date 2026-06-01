package Taller;

public class Caso1_Calculadora {
	 public double operar(double n1, double n2, String op) {

	        if (op.equalsIgnoreCase("suma")) {
	            return n1 + n2;

	        } else if (op.equalsIgnoreCase("resta")) {
	            return n1 - n2;

	        } else if (op.equalsIgnoreCase("multiplicacion")) {
	            return n1 * n2;

	        } else if (op.equalsIgnoreCase("division")) {

	            if (n2 == 0) {
	                System.out.println("No se puede dividir entre 0");
	                return 0;
	            }

	            return n1 / n2;
	        }

	        System.out.println("Operación inválida");
	        return 0;
	    }	 
	
}
