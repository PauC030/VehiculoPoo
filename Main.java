import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Moto moto = new Moto("Yamaha", 180, false);
        Bus bus = new Bus("Mercedes", 120, 40);

        moto.conducir();
        bus.conducir();

        System.out.print("Ingrese cuánto desea aumentar la velocidad de la moto: ");
        int aumentoMoto = scanner.nextInt();
        moto.aumentarVelocidad(aumentoMoto);
        moto.conducir();

        System.out.print("Ingrese cuánto desea aumentar la velocidad del bus: ");
        int aumentoBus = scanner.nextInt();
        bus.aumentarVelocidad(aumentoBus);
        bus.conducir();

        scanner.close();
    }
}
