package Excepciones;

import java.util.*;

public class Errores {
    public static void main(String[] args) {
        try {
            int resultado = dividir(10, 0);
            System.out.println("10 / 0 =  " + resultado);
        } catch (ArithmeticException exception) {
            System.out.println("No se puede dividir entre 0");
        }

        try {
            int resultado = dividir(10, 2);
            System.out.println("10 / 2 = " + resultado);
        } catch (ArithmeticException exception) {
            System.out.println("No se puede dividir entre 0");
        }

        List<String> datos = List.of("10", "20", "hola", "5", "abc");
        int suma = 0;
        int errores = 0;

        for (String dato : datos) {
            try {
                int numero = Integer.parseInt(dato);
                suma += numero;
            } catch (NumberFormatException e) {
                System.out.println("'" + dato + "' no es un número");
                errores++;
            }
        }
        System.out.println("Suma: " + suma + ". Datos incorrectos: " + errores);

    }

    public static int dividir(int a, int b) {
        return a / b;
    }
}
