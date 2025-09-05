package TALLER;

import java.util.Scanner;

public class actividad10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double saldo = 1000000;
        int opcion;

        do {
            System.out.println("Cajero Automático ");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Depositar dinero");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.printf("Su saldo actual es: $%,.2f%n", saldo);
                    break;
                case 2:
                    System.out.print("Ingrese la cantidad a retirar: ");
                    double retiro = scanner.nextDouble();
                    if (retiro > saldo) {
                        System.out.println("Saldo insuficiente.");
                    } else if (retiro <= 0) {
                        System.out.println("Cantidad inválida.");
                    } else {
                        saldo -= retiro;
                        System.out.printf("Retiro exitoso. Saldo restante: $%,.2f%n", saldo);
                    }
                    break;
                case 3:
                    System.out.print("Ingrese la cantidad a depositar: ");
                    double deposito = scanner.nextDouble();
                    if (deposito <= 0) {
                        System.out.println("Cantidad inválida.");
                    } else {
                        saldo += deposito;
                        System.out.printf("Depósito exitoso. Nuevo saldo: $%,.2f%n", saldo);
                    }
                    break;
                case 4:
                    System.out.println("Gracias por usar el cajero. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 4);

        scanner.close();
    }
}