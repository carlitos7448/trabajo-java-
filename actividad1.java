package TALLER;

import java.util.Scanner;

public class actividad1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese un número entero positivo: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Debe ingresar un número positivo.");
        } else {
            for (int i = 1; i <= n; i++) {
                if (i % 2 == 0) {
                    System.out.println(i + " es par");
                } else {
                    System.out.println(i + " es impar");
                }
            }
        }
        scanner.close();
    }
}
