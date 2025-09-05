package TALLER;

import java.util.Scanner;

public class actividad8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de números de la serie Fibonacci a mostrar: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Debe ingresar un número positivo.");
        } else {
            long a = 0, b = 1;
            System.out.print("Serie Fibonacci: ");

            for (int i = 1; i <= n; i++) {
                System.out.print(a + (i < n ? ", " : "\n"));
                long siguiente = a + b;
                a = b;
                b = siguiente;
            }
        }
        scanner.close();
    }
}