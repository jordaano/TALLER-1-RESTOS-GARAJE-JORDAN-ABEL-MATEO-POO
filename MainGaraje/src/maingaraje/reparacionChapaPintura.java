package maingaraje;

public class reparacionChapaPintura extends reparacion {

    public reparacionChapaPintura(int id, String descripcion) {
        super(id, descripcion);
    }

    @Override
    public double calcularPrecio() {
        return (numHoras * 30) + (precioMaterial * 1.3);
    }

    @Override
    public int consultarPlazo() {
        return 21;
    }
}