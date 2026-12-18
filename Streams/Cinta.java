package Streams;

import java.util.List;

public class Cinta {
    public static void main(String[] args) {

        List<Integer> numeros = List.of(4, 7, 10, 3, 8, 15, 6);
        List<String> jugadores = List.of("Antonio", "Fernando", "Manolo", "Marcos", "Casimiro");

        long pares = numeros.stream()
                .filter(n -> n % 2 == 0)
                .count();
        System.out.println("Numeros pares: " + pares);

        List<Integer> doble = numeros.stream()
                .map(n -> n * 2)
                .toList();
        System.out.println("Dobles: " + doble);

        List<String> conM = jugadores.stream()
                .filter(j -> j.startsWith("M"))
                .toList();
        System.out.println("Nombres que empiezan por M: " + conM);

        List<String> mayusculas = jugadores.stream()
                .map(j -> j.toUpperCase())
                .toList();
        System.out.println("Nombres en mayusculas: " + mayusculas);

        List<Integer> reto = numeros.stream()
                .filter(n -> n > 5)
                .map(n -> n * 10)
                .toList();
        System.out.println("Numeros multiplicados por 10: " + reto);

    }
}
