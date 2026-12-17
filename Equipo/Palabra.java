import java.util.*;

public class Palabra {
    public static void main(String[] args) {
        String palabra = "banana";

        Map<Character, Integer> total = contarLetras(palabra);
        System.out.println(total);
    }

    public static Map<Character, Integer> contarLetras(String palabra) {
        Map<Character, Integer> libreta = new HashMap<>();

        for (int i = 0; i < palabra.length(); i++) {
            char letras = palabra.charAt(i);
            if (libreta.containsKey(letras)) {
                int numeroDeLetras = libreta.get(letras);
                libreta.put(letras, numeroDeLetras + 1);
            } else {
                libreta.put(letras, 1);

            }
        }
        return libreta;
    }
}