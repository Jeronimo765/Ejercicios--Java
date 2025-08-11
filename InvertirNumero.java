import java.util.Scanner;

public class InvertirNumero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa Un numero:");
        int numero = scanner.nextInt();

        int numeroOriginal = numero;
        int numeroInvertido = 0;

        while (numero != 0) {
            int digito = numero % 10;
            numeroInvertido = numeroInvertido * 10 + digito;
            numero = numero / 10;
        }

        System.out.println("El numero" + numeroOriginal + "al reves es:" + numeroInvertido);

        scanner.close();
    }
}
