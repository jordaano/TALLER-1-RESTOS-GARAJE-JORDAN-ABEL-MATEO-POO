package maingaraje;

public class garaje {

    private trabajos[] listaTrabajos;
    private int contadorId;
    private int totalTrabajos;

    public garaje(int capacidad) {
        listaTrabajos = new trabajos[capacidad];
        contadorId = 0;
        totalTrabajos = 0;
    }

    public int generarId() {
        return contadorId++;
    }

    public void registrar(trabajos t) {
        if (totalTrabajos < listaTrabajos.length) {
            listaTrabajos[totalTrabajos] = t;
            totalTrabajos++;
            System.out.println("Trabajo registrado con ID: " + t.getId());
        } else {
            System.out.println("Garaje lleno.");
        }
    }

    public void aumentarHoras(int id, int horas) {
        trabajos t = buscar(id);
        if (t != null) {
            t.aumentarHoras(horas);
        } else {
            System.out.println("Trabajo no encontrado.");
        }
    }

    public void aumentarCosto(int id, double costo) {
        trabajos t = buscar(id);
        if (t != null) {

            t.aumentarCosto(costo);
        } else {
            System.out.println("Trabajo no encontrado.");
        }
    }

    public void finalizar(int id) {
        trabajos t = buscar(id);
        if (t != null) {
            t.finalizar();
        } else {
            System.out.println("Trabajo no encontrado.");
        }
    }

    public void mostrar(int id) {
        trabajos t = buscar(id);
        if (t != null) {
            System.out.println(t.toString());
        } else {
            System.out.println("Trabajo no encontrado.");
        }
    }

    public void consultarPlazo(int id) {
        trabajos t = buscar(id);
        if (t != null) {
            System.out.println("Plazo maximo: " + t.consultarPlazo() + " dias");
        } else {
            System.out.println("Trabajo no encontrado.");
        }
    }

    public void mostrarTodo() {
        if (totalTrabajos == 0) {
            System.out.println("No hay trabajos registrados.");
        } else {
            for (int i = 0; i < totalTrabajos; i++) {
                System.out.println(listaTrabajos[i].toString());
            }
        }
    }

    private trabajos buscar(int id) {
        for (int i = 0; i < totalTrabajos; i++) {
            if (listaTrabajos[i].getId() == id) {
                return listaTrabajos[i];
            }
        }
        return null;
    }

    public void finalizarVencidos() {
        boolean hayVencidos = false;
        for (int i = 0; i < totalTrabajos; i++) {
            trabajos t = listaTrabajos[i];
            if (!t.getEstado() && t.plazoVencido()) {
                t.finalizar();
                System.out.println("Trabajo ID " + t.getId()
                        + " marcado como finalizado por plazo vencido.");
                hayVencidos = true;
            }
        }
        if (!hayVencidos) {
            System.out.println("No hay trabajos con plazo vencido.");
        }
    }

}
