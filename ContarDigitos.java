import java.util.Scanner;

public class ContarDigitos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese un numero: ");
        String numero = scanner.nextLine();

        int cantidadDigitos = numero.length();

        System.out.println("El numero tiene" + cantidadDigitos + "digitos");

        scanner.close();
        

    }
}
