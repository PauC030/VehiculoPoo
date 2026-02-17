public class Moto extends Vehiculo {

    private boolean tieneSidecar;

    public Moto(String marca, int velocidadMaxima, boolean tieneSidecar) {
        super(marca, velocidadMaxima);
        this.tieneSidecar = tieneSidecar;
    }

    @Override
    public void conducir() {
        System.out.println("La moto de marca " + marca +
                " avanza a " + velocidadActual + " km/h sobre dos ruedas.");
    }
}
