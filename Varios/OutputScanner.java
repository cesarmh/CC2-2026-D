import java.util.Scanner;
import java.io.BufferedReader;
public class OutputScanner {
	public static void main(String[] args) {
		Scanner lector = new Scanner(System.in);
		System.out.print("Ingrese Nombre: ");
		String nombre = lector.nextLine();
		System.out.print("Ingrese edad: ");
		int edad = lector.nextInt();
		System.out.printf("Nombre: %s \nEdad: %d\n", nombre, edad);
		System.out.print("Ingrese su altura en metros: ");
		double altura = lector.nextDouble();
		System.out.print("Altura en metros: ");
		System.out.print(altura);

	}
}

