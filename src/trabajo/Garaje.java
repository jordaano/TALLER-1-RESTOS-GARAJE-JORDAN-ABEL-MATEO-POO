package trabajo;

import java.util.ArrayList;
import java.util.Scanner;

public class Garaje {
    private ArrayList<Trabajo> trabajos;

    public Garaje() {
        this.trabajos = new ArrayList<>();
    }

    public void registrarTrabajo(Trabajo t) {
        trabajos.add(t);
        System.out.println("✅ Trabajo registrado con ID: " + t.getIdTrabajo());
    }

    public Trabajo buscarTrabajo(int id) {
        for (Trabajo t : trabajos) {
            if (t.getIdTrabajo() == id) {
                return t;
            }
        }
        return null;
    }

    public void aumentarHoras() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce el ID del trabajo para sumarle horas: ");
        int id = sc.nextInt();
        
        Trabajo t = buscarTrabajo(id);
        if (t != null) {
            System.out.print("¿Cuántas horas le vas a agregar?: ");
            int horas = sc.nextInt();
            t.aumentarHoras(horas);
            System.out.println("👍 Horas agregadas con éxito.");
        } else {
            System.out.println("❌ Trabajo no encontrado.");
        }
    }

    public void aumentarCostoPiezas() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce el ID del trabajo para sumarle materiales: ");
        int id = sc.nextInt();
        
        Trabajo t = buscarTrabajo(id);
        if (t != null) {
            if (t instanceof Reparacion) {
                System.out.print("¿Cuánto dinero gastaste en piezas/materiales?: $");
                double costo = sc.nextDouble();
                ((Reparacion) t).aumentarCostoMaterial(costo);
                System.out.println("👍 Costo de material acumulado.");
            } else {
                System.out.println("❌ Las revisiones no acumulan materiales.");
            }
        } else {
            System.out.println("❌ Trabajo no encontrado.");
        }
    }

    // RETO 22: NUEVA FUNCIÓN AUTOMÁTICA ADENTRO DEL GARAJE
    public void cierreCajaMasivo() {
        Scanner sc = new Scanner(System.in);
        System.out.print("¿Cuántos días globales han transcurrido en el taller?: ");
        int diasTranscurridos = sc.nextInt();

        int contadorFinalizados = 0;
        for (Trabajo t : trabajos) {
            if (!t.isFinalizado()) {
                int plazoMaximo = obtenerPlazoManual(t);
                if (diasTranscurridos > plazoMaximo) {
                    t.finalizarTrabajo(); // Bloquea el trabajo marcándolo como finalizado automáticamente
                    System.out.println("-> ID: " + t.getIdTrabajo() + " VENCIDO y bloqueado por tiempo límite.");
                    contadorFinalizados++;
                }
            }
        }
        System.out.println("\nSe cerraron automáticamente " + contadorFinalizados + " trabajos expirados.");
        System.out.println("🌟 LOGRO OBTENIDO: [Ejecutor de Plazos] 🌟");
    }

    private double calcularPrecioManual(Trabajo t) {
        double precioFijo = t.getNumeroHoras() * 30.0;
        if (t instanceof RepMecanica) {
            return precioFijo + (((Reparacion) t).getPrecioMaterial() * 1.1);
        } else if (t instanceof RepPintura) {
            return precioFijo + (((Reparacion) t).getPrecioMaterial() * 1.3);
        } else if (t instanceof Revision) {
            return precioFijo + 20.0;
        }
        return 0.0;
    }

    private int obtenerPlazoManual(Trabajo t) {
        if (t instanceof RepMecanica) return 14;
        if (t instanceof RepPintura) return 21;
        if (t instanceof Revision) return 7;
        return 0;
    }

    public void mostrarTodo() {
        if (trabajos.isEmpty()) {
            System.out.println("El garaje está vacío.");
            return;
        }
        System.out.println("\n=== REPORTES FINALES DEL TALLER ===");
        for (Trabajo t : trabajos) {
            System.out.println("ID: " + t.getIdTrabajo() + 
                               " | Descripción: " + t.getDescripcion() + 
                               " | Horas Invertidas: " + t.getNumeroHoras() + 
                               " | Plazo Máximo: " + obtenerPlazoManual(t) + " dias" +
                               " | Finalizado: " + (t.isFinalizado() ? "SI" : "NO") +
                               " | Total a Pagar: $" + calcularPrecioManual(t));
        }
    }
}
