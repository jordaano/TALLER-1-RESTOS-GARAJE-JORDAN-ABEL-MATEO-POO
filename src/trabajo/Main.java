package trabajo;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Garaje miGaraje = new Garaje();
        Scanner teclado = new Scanner(System.in);
        int contadorId = 0; 
        int opcion = 0;

        do {
            System.out.println("\n========================================");
            System.out.println("       MENU INTERACTIVO DEL GARAJE      ");
            System.out.println("========================================");
            System.out.println("1. Registrar nuevo trabajo (Mecánica, Pintura o Revisión)");
            System.out.println("2. Agregar horas invertidas a un trabajo");
            System.out.println("3. Agregar dinero invertido en materiales/piezas");
            System.out.println("4. Ver todo lo registrado en el taller");
            System.out.println("5. RETO 22: Cierre de Caja Masivo (Ejecutor de Plazos)");
            System.out.println("6. Finalizar el registro y salir del programa");
            System.out.print("Elige una opción (1-6): ");
            
            opcion = teclado.nextInt();
            teclado.nextLine(); // Limpiar el buffer del Scanner

            switch (opcion) {
                case 1:
                    System.out.println("\n--- REGISTRO DE NUEVO TRABAJO ---");
                    System.out.println("1. Mecánica (14 días plazo)");
                    System.out.println("2. Pintura (21 días plazo)");
                    System.out.println("3. Revisión (7 días plazo)");
                    System.out.print("Selecciona el tipo de trabajo (1-3): ");
                    int tipo = teclado.nextInt();
                    teclado.nextLine(); // Limpiar buffer

                    System.out.print("Introduce la descripción del problema/vehículo: ");
                    String desc = teclado.nextLine();

                    if (tipo == 1) {
                        miGaraje.registrarTrabajo(new RepMecanica(contadorId, desc));
                        contadorId++;
                    } else if (tipo == 2) {
                        miGaraje.registrarTrabajo(new RepPintura(contadorId, desc));
                        contadorId++;
                    } else if (tipo == 3) {
                        miGaraje.registrarTrabajo(new Revision(contadorId, desc));
                        contadorId++;
                    } else {
                        System.out.println("❌ Opción incorrecta. No se registró nada.");
                    }
                    break;

                case 2:
                    System.out.println("\n--- AGREGAR TIEMPO INVERTIDO ---");
                    miGaraje.aumentarHoras(); 
                    break;

                case 3:
                    System.out.println("\n--- AGREGAR DINERO INVERTIDO (MATERIALES) ---");
                    miGaraje.aumentarCostoPiezas(); 
                    break;

                case 4:
                    miGaraje.mostrarTodo(); 
                    break;

                case 5:
                    System.out.println("\n--- RETO 22: CIERRE DE CAJA MASIVO ---");
                    miGaraje.cierreCajaMasivo(); // Llama a la función del reto sin parámetros
                    break;

                case 6:
                    System.out.println("\nFinalizando el registro del taller... ¡Guardado completo! Hecho.");
                    break;

                default:
                    System.out.println("❌ Opción inválida. Intenta con un número del 1 al 6.");
            }
        } while (opcion != 6); 

        teclado.close();
    }
}
