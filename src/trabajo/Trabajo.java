package trabajo;

public class Trabajo {
    protected int idTrabajo;
    protected String descripcion;
    protected int numeroHoras;
    protected boolean finalizado;

    public Trabajo(int idTrabajo, String descripcion) {
        this.idTrabajo = idTrabajo;
        this.descripcion = descripcion;
        this.numeroHoras = 0;
        this.finalizado = false;
    }

    public void aumentarHoras(int horas) {
        if (!finalizado) {
            this.numeroHoras += horas;
        } else {
            System.out.println("No se pueden aumentar horas: El trabajo ya esta finalizado.");
        }
    }

    public void finalizarTrabajo() {
        this.finalizado = true;
    }

    public int getIdTrabajo() { return idTrabajo; }
    public String getDescripcion() { return descripcion; }
    public int getNumeroHoras() { return numeroHoras; }
    public boolean isFinalizado() { return finalizado; }
}
