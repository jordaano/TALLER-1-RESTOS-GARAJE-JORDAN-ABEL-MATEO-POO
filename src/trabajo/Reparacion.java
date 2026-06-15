package trabajo;

public class Reparacion extends Trabajo {
    protected double precioMaterial;

    public Reparacion(int idTrabajo, String descripcion) {
        super(idTrabajo, descripcion);
        this.precioMaterial = 0.0;
    }

    public void aumentarCostoMaterial(double price) {
        if (!finalizado) {
            this.precioMaterial += price;
        } else {
            System.out.println("No se puede alterar el costo material: Reparacion finalizada.");
        }
    }

    public double getPrecioMaterial() { return precioMaterial; }
}
