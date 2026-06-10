package maingaraje;

public class revision extends trabajos {

    public revision(int id, String descripcion) {
        super(id, descripcion);
    }

    @Override
    public double calcularPrecio() {
        return (numHoras * 30) + 20;
    }

    @Override
    public int consultarPlazo() {
        return 7;
    }
}