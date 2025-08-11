import java.util.Scanner;

public class SumaDeDigitos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingresa un numero: ");
        int numero = scanner.nextInt();

        int suma = 0;
        int numeroOriginal = numero;

        while (numero != 0) {
            int digito = numero % 10;
            suma += digito;
            numero = numero / 10;
        }

        System.out.println("La suma de los digitos de" + numeroOriginal + "es:" + suma);

        scanner.close();
    }
}
