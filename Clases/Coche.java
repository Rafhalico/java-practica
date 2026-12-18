package Clases;

public class Coche {
    private String marca;
    private String modelo;
    private int velocidad;

    public Coche(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidad = 0;
    }

    public void acelerar(int incremento) {
        if (incremento < 0) {
            throw new IllegalArgumentException("El incremento no puede ser negativo"); 
        }
        velocidad += incremento;
    }

    public void frenar(int decremento) {
        if (decremento < 0) {
            throw new IllegalArgumentException("El incremento no puede ser negativo");
        }
        velocidad -= decremento;
        if (velocidad < 0) {
            velocidad = 0;
        }
    }

    public int getVelocidad() {
        return velocidad;
    }
    
    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }
    public void mostrarInformacion() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Velocidad: " + velocidad + " km/h");
    }
}