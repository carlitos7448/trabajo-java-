package TALLER;

import java.util.Scanner;

public class actividad9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final String PASSWORD = "carlitos-24";
        String entrada;

        do {
            System.out.print("Ingrese la contraseña: ");
            entrada = scanner.nextLine();

            if (!entrada.equals(PASSWORD)) {
                System.out.println("Contraseña incorrecta. Intente de nuevo.");
            }
        } while (!entrada.equals(PASSWORD));

        System.out.println("Contraseña correcta. Acceso concedido.");
        scanner.close();
    }
}