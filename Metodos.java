public class Metodos {

    public static void main(String[] args) {
        saludar("Rafa", 26);
        int resultado = multiplicar(4, 5);
        System.out.println("El resultado de la multiplicación es: " + resultado);
        boolean diezEsPar = esPar(10);
        System.out.println("El número es par: " + diezEsPar);
        String calificacion = calificar(8.5);
        System.out.println("La calificación es: " + calificacion);
        for (int i = 1; i <= 20; i++) {
            if (esPar(i)) {
                System.out.println(i);
            }
        }
    }

    public static void saludar(String nombre, int edad) {
        System.out.println("¡Hola, me llamo " + nombre + " y tengo " + edad + " años!");
    }

    public static int multiplicar(int a, int b) {
        return a * b;
    }

    public static boolean esPar(int numero) {
        return numero % 2 == 0;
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
