package maingaraje;
import java.util.Scanner;

public class MainGaraje {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        garaje garaje = new garaje(100);
        int opcion;

        do {
            System.out.println("\n=== MENU GARAJE ===");
            System.out.println("1. Registrar trabajo");
            System.out.println("2. Aumentar horas");
            System.out.println("3. Aumentar costo de material");
            System.out.println("4. Finalizar trabajo");
            System.out.println("5. Mostrar trabajo");
            System.out.println("6. Consultar plazo");
            System.out.println("7. Mostrar todos");
            System.out.println("8. Finalizar trabajos vencidos");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Tipo (1=Mecanica, 2=ChapaPintura, 3=Revision): ");
                    int tipo = sc.nextInt(); sc.nextLine();
                    System.out.print("Descripcion: ");
                    String desc = sc.nextLine();
                    int nuevoId = garaje.generarId();
                    trabajos t;
                    if (tipo == 1){
                        t = new reparacionMecanica(nuevoId, desc);
                    }
                    else if (tipo == 2){
                        t = new reparacionChapaPintura(nuevoId, desc);
                    }
                    else{
                        t = new revision(nuevoId, desc);
                    }
                    garaje.registrar(t);
                    break;
                case 2:
                    System.out.print("ID: ");
                    int idH = sc.nextInt();
                    System.out.print("Horas: ");
                    int horas = sc.nextInt();
                    garaje.aumentarHoras(idH, horas);
                    break;
                    
                case 3:
                    System.out.print("ID: ");
                    int idC = sc.nextInt();
                    System.out.print("Costo: ");
                    garaje.aumentarCosto(idC, sc.nextDouble());
                    break;
                case 4:
                    System.out.print("ID: ");
                    garaje.finalizar(sc.nextInt());
                    break;
                case 5:
                    System.out.print("ID: ");
                    garaje.mostrar(sc.nextInt());
                    break;
                case 6:
                    System.out.print("ID: ");
                    garaje.consultarPlazo(sc.nextInt());
                    break;
                case 7:
                    garaje.mostrarTodo();
                    break;
                case 8:
                    garaje.finalizarVencidos();
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}