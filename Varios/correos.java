import java.util.Scanner;
import java.io.*;
public class correos{
    public static void main(String[] args) throws Exception{
        // Scanner sc = new Scanner(System.in);
        // BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        // System.out.print("Ingrese su nombre: ");
        // String nombre =  bf.readLine();
        // System.out.print("Ingrese su apellido: ");
        // String apellido =  sc.nextLine();
        // String username = nombre.substring(0,1) +  apellido;
        // username = username.toLowerCase();
        // System.out.println("Su username es: " + username);
    String fruta = "Manzana";

    switch (fruta.toLowerCase()) {
        case "manzana":
            System.out.println("Es una manzana.");
            break;
        case "pera":
            System.out.println("Es una pera.");
            break;
        default:
            System.out.println("Fruta desconocida.");
            break;
    }

    }
}