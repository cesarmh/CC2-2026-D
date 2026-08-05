
import java.util.Scanner;

public class UsernameGenerator {
	public static void main(String[] args) {
		//definir Scanner para lectura
		Scanner lector = new Scanner(System.in);
		//leer datos del usuario
		System.out.print("Ingrese primer nombre: ");
		String primernombre = lector.nextLine();
		System.out.print("Ingrese primer apellido: ");
		String primerapellido = lector.nextLine();
		// generar username  y desplegarlo
		String primeraletra = primernombre.substring(0,1);
		String username = primeraletra + primerapellido;
		username = username.toLowerCase();
		System.out.printf("Username: %s \n", username);
	}
}




