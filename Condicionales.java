public class Condicionales {
    public static void main(String[] args) {

        int numero = 14;

        if (numero % 2 == 0) {
            System.out.println("El numero es par");
        } else {
            System.out.println("El numero es impar");
        }

        int edad = 18;
        boolean tieneEntrada = true;

        if (edad >= 18 && tieneEntrada) {
            System.out.println("Puedes entrar al concierto");
        } else {
            System.out.println("No puedes entrar al concierto");
        }

        double nota = 6.5;

        if (nota < 5) {
            System.out.println("Suspenso");
        } else if (nota < 7) {
            System.out.println("Aprobado");
        } else if (nota < 9) {
            System.out.println("Notable");
        } else {
            System.out.println("Sobresaliente");
        }

    }
}