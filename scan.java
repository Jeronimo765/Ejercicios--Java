import java.util.Scanner;

public class scan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa el primer numero: ");
        Integer numero1 = scanner.nextInt(); 

        System.out.print("Ingresa el segundo numero: ");
        Integer numero2 = scanner.nextInt();  

        Integer resultado = numero1 + numero2;

        System.out.println("El resultado de la suma es: " + resultado);

        scanner.close(); 
    }
}
