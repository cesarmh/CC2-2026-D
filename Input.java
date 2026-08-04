import java.util.Scanner;
public class Input {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Ingrese su nombre: ");
		String nombre = sc.nextLine();
		// String nombre = "Pedrito";
		System.out.print("Nombre: ");
		System.out.print(nombre);
		System.out.println();		//cambio de linea
		System.out.println("Edad: 20");

		// ejemplo println
		System.out.println("Nombre: " + nombre);
		System.out.println("Edad: " + 20);

		// ejemplo printf
		System.out.printf("Nombre: %s \nEdad: %d\n", nombre, 20);
		

	}
}