public class GestorNotas {
    public static void main(String[] args) {
        double[] notas = { 6.5, 8.0, 4.5, 9.2, 7.0, 3.8 };
        mostrarNotas(notas);
        
        double media = calcularMedia(notas);
        System.out.println("La nota media de todos los exámanes es: " + media + " → " + calificar(media));

        double maxima = calcularMaxima(notas);
        System.out.println("La nota máxima es: " + maxima + " → " + calificar(maxima));

        int aprobados = calcularAprobados(notas);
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

    public static double calcularSuma(double[] notas) {
        double suma = 0;
        for (double nota : notas) {
            suma += nota;
        }
        return suma;
    }

    public static double calcularMedia(double[] notas) {
        double media = calcularSuma(notas) / notas.length;
        return media;
    }

    public static double calcularMaxima(double[] notas) {
        double maxima = notas[0];
        for (double nota : notas) {
            if (nota > maxima) {
                maxima = nota;
            }
        }
        return maxima;
    }

    public static int calcularAprobados(double[] notas) {
        int aprobados = 0;
        for (double nota : notas) {
            if (nota >= 5) {
                aprobados++;
            }
        }
        return aprobados;
    }

    public static void mostrarNotas(double[] notas) {
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Exámen " + (i + 1) + ": " + notas[i] + " → " + calificar(notas[i]));
        }
    }
}
