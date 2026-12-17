import java.util.*;

public class Partido {
    public static void main(String[] args) {
        List<String> goleadores = List.of("Pedri", "Lewandowski", "Pedri", "Yamal", "Pedri");

        Map<String, Integer> resultado = contarGoles(goleadores);
        System.out.println(resultado);

    }

    public static Map<String, Integer> contarGoles(List<String> goleadores) {
        Map<String, Integer> libreta = new HashMap<>();

        for (String jugador : goleadores) {
            if (libreta.containsKey(jugador)) {
                int golesQueLleva = libreta.get(jugador);
                libreta.put(jugador, golesQueLleva + 1);
            } else {
                libreta.put(jugador, 1);
            }
        }
        return libreta;
    }
}
