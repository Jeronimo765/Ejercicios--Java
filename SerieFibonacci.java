import java.util.Scanner;

public class SerieFibonacci {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); 

        System.out.print("Ingrese la cantidad de términos de la serie Fibonacci: ");
        int N = sc.nextInt(); 

        int primero = 0; 
        int segundo = 1; 
        System.out.println("Serie Fibonacci de " + N + " términos:");


        for (int i = 1; i <= N; i++) {
            System.out.print(primero + " "); 

            
            int siguiente = primero + segundo;

            
            primero = segundo;
            segundo = siguiente;
        }

        sc.close(); 
    }
}