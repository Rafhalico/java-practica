import java.util.*;

public class Equipo {
    public static void main(String[] args) {
        List<String> jugadores = new ArrayList<>();
        jugadores.add("Antonio");
        jugadores.add("Fernando");
        jugadores.add("Antonio");
        jugadores.add("Manolo");
        jugadores.add("Marcos");

        System.out.println("Numero de jugadores: " + jugadores.size());
        System.out.println("Primer jugador inscrito: " + jugadores.get(0));
        System.out.println("Plantilla completa:");
        for (String jugador : jugadores) {
            System.out.println(" - " + jugador);
        }

        Set<String> jugadoresUnicos = new HashSet<>(jugadores);
        jugadoresUnicos.add("Antonio");
        jugadoresUnicos.add("Fernando");
        jugadoresUnicos.add("Antonio");
        jugadoresUnicos.add("Manolo");
        jugadoresUnicos.add("Marcos");

        System.out.println("Tenemos un total de " + jugadoresUnicos.size() + " jugadores unicos en el equipo.");

        Map<String, Integer> jugadoresDorsal = new HashMap<>(jugadores);
        jugadoresDorsal.put("Antonio", 10);
        jugadoresDorsal.put("Fernando", 7);
        jugadoresDorsal.put("Manolo", 5);
        jugadoresDorsal.put("Casimiro", 66);

        System.out.println("El dorsal de Antonio es el : " + jugadoresDorsal.get("Antonio"));
        System.out.println("¿Tenemos en plantilla algun jugador que se llame luis? " + jugadoresDorsal.containsKey("Luis"));
        for (String jugador : jugadoresDorsal.keySet()) {
            
            System.out.println(jugador + " lleva el dorsal: " + jugadoresDorsal.get(jugador));
        }
    }
}
