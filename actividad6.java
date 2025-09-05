package TALLER;

import java.util.Scanner;

public class actividad6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese un número entero positivo: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Debe ingresar un número positivo.");
        } else {
            int suma = 0;
            for (int i = 2; i <= n; i += 2) {
                suma = suma + i;
            }
            System.out.println("La suma de los números pares desde 1 hasta " + n + " es: " + suma);
        }
        scanner.close();
    }
}