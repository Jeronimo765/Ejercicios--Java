import java.util.Scanner;
public class NumeroPerfecto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa un numero:");
        int numero = scanner.nextInt();

        int suma = 0;

        for (int i = 1; i < numero; i++) {
            if (numero % i == 0) {
                suma += i;
            }
        }

        if (suma == numero) {
            System.out.println(numero + "esun numero perfecto");

        } else {
            System.out.println(numero + "no es un numero perfecto");
        }

        scanner.close();
    }
        
}
