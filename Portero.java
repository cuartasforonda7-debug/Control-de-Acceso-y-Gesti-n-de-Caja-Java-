import java.util.Scanner;

/**
 * SISTEMA DE CONTROL DE ACCESO - DISCOTECA
 * * Este programa gestiona el flujo de entrada de un establecimiento,
 * validando reglas de negocio como mayoría de edad, acceso VIP
 * y contabilidad de ingresos en caja.
 * * Conceptos aplicados: Ciclos, Condicionales, Acumuladores y Gestión de Memoria.
 */
public class Portero {

    public static void main(String[] args) {

        // Uso de try-with-resources para asegurar el cierre del Scanner automáticamente
        try (Scanner scanner = new Scanner(System.in)) {

            // --- Inicialización de variables de negocio ---
            boolean discotecaAbierta = true; 
            double totalCaja = 0.0;            
            int menoresRechazados = 0;       

            System.out.println("=== INICIO DE JORNADA - SISTEMA DE ACCESO ===");

            while (discotecaAbierta) {

                // --- Captura de información del cliente ---
                System.out.print("\nIngrese el nombre del cliente: ");
                String nombre = scanner.next();

                System.out.print("Ingrese la edad de " + nombre + ": ");
                int edad = scanner.nextInt();
                scanner.nextLine(); // Limpieza de buffer necesaria tras nextInt()

                // --- Lógica de validación de acceso ---
                if (edad >= 18) {
                    System.out.print("¿Posee membresía VIP? (true/false): ");
                    boolean vip = scanner.nextBoolean();

                    if (vip) {
                        System.out.println(">> [ACCESO CONCEDIDO]: " + nombre + " entra sin costo (Beneficio VIP).");
                    } else {
                        System.out.println(">> [ACCESO CONCEDIDO]: " + nombre + " debe pagar $20.000.");
                        totalCaja += 20000; // Operador de suma combinada
                    }
                } else {
                    System.out.println(">> [ACCESO DENEGADO]: " + nombre + " es menor de edad.");
                    menoresRechazados++; 
                }

                // --- Control de flujo del programa ---
                System.out.print("\n¿Hay más personas esperando en la fila? (true/false): ");
                discotecaAbierta = scanner.nextBoolean();
                scanner.nextLine(); // Limpieza de buffer final
            }

            // --- Reporte de auditoría final ---
            System.out.println("\n" + "=".repeat(40));
            System.out.println("         REPORTE DE CIERRE DE CAJA         ");
            System.out.println("=".repeat(40));
            System.out.printf("Total recaudado hoy:      $%,.2f%n", totalCaja);
            System.out.println("Clientes menores rechazados: " + menoresRechazados);
            System.out.println("Estado del sistema:       Cerrado exitosamente");
            System.out.println("=".repeat(40));

        } catch (Exception e) {
            System.out.println("Error en el sistema: Entrada de datos no válida.");
        }
    }
}
