import java.io.*;

public class Lectura {
 public static void main(String[] args) throws Exception {
  InputStreamReader x = new InputStreamReader(System.in); 
   BufferedReader teclado = new BufferedReader(x);
   System.out.print("Ingrese su nombre: ");
   String linea = teclado.readLine();
   int numero = Integer.parseInt(linea);
	 System.out.println("Su nombre es: " + linea);
  }
}


