public class Vehiculo {

    protected String marca;
    protected int velocidadMaxima;
    protected int velocidadActual;

    public Vehiculo(String marca, int velocidadMaxima) {
        this.marca = marca;
        this.velocidadMaxima = velocidadMaxima;
        this.velocidadActual = 0;
    }

    public void conducir() {
        System.out.println("El vehículo de marca " + marca + " está avanzando.");
    }

    public void aumentarVelocidad(int aumento) {

        if (velocidadActual + aumento <= velocidadMaxima) {
            velocidadActual += aumento;
            System.out.println("Velocidad actual: " + velocidadActual + " km/h");
        } else {
            velocidadActual = velocidadMaxima;
            System.out.println("No se puede superar la velocidad máxima.");
            System.out.println("Velocidad actual ajustada a: " + velocidadMaxima + " km/h");
        }
    }
}
