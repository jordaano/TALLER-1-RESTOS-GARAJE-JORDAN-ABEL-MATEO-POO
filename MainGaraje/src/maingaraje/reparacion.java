package maingaraje;

public abstract class reparacion extends trabajos {
    protected double precioMaterial;

    public reparacion(int id, String descripcion) {
        super(id, descripcion);
        this.precioMaterial = 0.0;
    }

    public double getPrecioMaterial() { return precioMaterial; }

    @Override
    public void aumentarCosto(double costo) {
        if (!estado) {
            precioMaterial += costo;
        } else {
            System.out.println("Reparacion finalizada, no se puede aumentar el costo.");
        }
    }
}