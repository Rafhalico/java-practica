package Figuras;

public class Dibujo {
    public static void main(String[] args) {
        Figura[] figuras = {
                new Circulo(2),
                new Rectangulo(3, 4),
                new Triangulo(5, 6)
        };

        for (Figura figura : figuras) {
            System.out.println("Figura: " + figura.getNombre());
            System.out.println("Área: " + figura.calcularArea());
            System.out.println();
        }
    }

}
