package maingaraje;

public class reparacionMecanica extends reparacion {

    public reparacionMecanica(int id, String descripcion) {
        super(id, descripcion);
    }

    @Override
    public double calcularPrecio() {
        double fijo = numHoras * 30;
        double precio = fijo + (precioMaterial * 1.1);
        return precio;
    }

    @Override
    public int consultarPlazo() {
        return 14;
    }
}