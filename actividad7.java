package TALLER;

import java.util.Scanner;
import java.util.Random;

public class actividad7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int secreto = random.nextInt(50) + 1;
        int intento;

        System.out.println("Adivina el número secreto entre 1 y 50.");

        do {
            System.out.print("Ingrese su intento: ");
            intento = scanner.nextInt();

            if (intento < secreto) {
                System.out.println("El número es mayor.");
            } else if (intento > secreto) {
                System.out.println("El número es menor.");
            } else {
                System.out.println("¡Felicidades! Adivinaste el número.");
            }
        } while (intento != secreto);

        scanner.close();
    }
}