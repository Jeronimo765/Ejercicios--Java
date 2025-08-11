import java.util.Scanner;

public class MultiplosDeTres {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa un numero entero N:");
        int N = scanner.nextInt();

        System.out.println("Multiplos de 3 entre 1 y" + N + ":");

        for (int i = 1; i <= N; i++) {
            if (i % 3 == 0) {
                System.out.println(i);
            }
        }
        scanner.close();
    }
}
