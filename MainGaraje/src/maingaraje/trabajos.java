package maingaraje;
import java.time.LocalDate;
public abstract class trabajos {
    protected int id;
    protected String descripcion;
    protected int numHoras;
    protected boolean estado;
    protected LocalDate fechaRegistro;
    public trabajos(int id, String descripcion) {
        this.id = id;
        this.descripcion = descripcion;
        this.numHoras = 0;
        this.estado = false;
        this.fechaRegistro = LocalDate.now();
    }
    public LocalDate getFechaRegistro() {
        return fechaRegistro; 
    }
    public int getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getNumHoras() {
        return numHoras;
    }

    public boolean isEstado() {
        return estado;
    }
    public boolean getEstado(){
        return estado;
    }
    public boolean plazoVencido() {
        LocalDate fechaLimite = fechaRegistro.plusDays(consultarPlazo());
        return LocalDate.now().isAfter(fechaLimite);
    }
    public void aumentarCosto(double costo) {
        System.out.println("Este trabajo no tiene costo de material.");
    }

    public void aumentarHoras(int h) {
        if (!estado) {
            numHoras += h;
        } else {
            System.out.println("Trabajo finalizado, no se pueden añadir horas.");
        }
    }

    public void finalizar() {
        if (!estado) {
            estado = true;
            System.out.println("Trabajo " + id + " finalizado.");
        } else {
            System.out.println("El trabajo ya estaba finalizado.");
        }
    }

    public abstract double calcularPrecio();
    public abstract int consultarPlazo();

    @Override
    public String toString() {
        return "ID: " + id +
               " | Descripcion: " + descripcion +
               " | Horas: " + numHoras +
               " | Estado: " + (estado ? "Finalizado" : "En proceso") +
               " | Precio: $" + calcularPrecio() +
               " | Plazo: " + consultarPlazo() + " dias" +
               " | Fecha registro: " + fechaRegistro +
               " | Vencido: " + (plazoVencido() ? "Si" : "No");
    }
}