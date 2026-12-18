package Clases;

public class Garaje {
    public static void main(String[] args) {
        Coche coche1 = new Coche("Seat", "Ibiza");
        Coche coche2 = new Coche("Toyota", "Corolla");
        CocheElectrico coche3 = new CocheElectrico("Tesla", "Model S");

        coche1.acelerar(50);
        coche2.acelerar(60);
        coche3.cargarBatería(50);
        coche3.acelerar(80);
        coche2.frenar(60);
        coche1.frenar(500);

        coche1.mostrarInformacion();
        coche2.mostrarInformacion();
        coche3.mostrarInformacion();

        System.out.println("Velocidad del coche 1: " + coche1.getVelocidad() + " km/h");
        System.out.println("Velocidad del coche 2: " + coche2.getVelocidad() + " km/h");
        System.out.println("Batería del coche 3: " + coche3.getBatería() + "%");

        try {
            coche1.acelerar(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

    }

}
