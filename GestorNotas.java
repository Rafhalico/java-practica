public class GestorNotas {
    public static void main(String[] args) {
        double[] notas = { 6.5, 8.0, 4.5, 9.2, 7.0, 3.8 };
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Exámen " + (i + 1) + ": " + notas[i] + " → " + calificar(notas[i]));
        }
        double suma = 0;
        for (double nota : notas) {
            suma += nota;
        }
        double media = suma / notas.length;
        System.out.println("La nota media de todos los exámanes es: " + media + " → " + calificar(media));

        double maxima = notas[0];
        for (double nota : notas) {
            if (nota > maxima) {
                maxima = nota;
            }
        }
        System.out.println("La nota máxima es: " + maxima + " → " + calificar(maxima));

        int aprobados = 0;
        for (double nota : notas) {
            if (nota >= 5) {
                aprobados++;
            }
        }
        System.out.println("El número de aprobados es: " + aprobados);
    }

    public static String calificar(double nota) {
        if (nota < 5) {
            return "Suspenso";
        } else if (nota < 7) {
            return "Aprobado";
        } else if (nota < 9) {
            return "Notable";
        } else {
            return "Sobresaliente";
        }
    }
}
