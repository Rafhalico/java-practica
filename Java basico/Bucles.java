public class Bucles {
    public static void main(String[] args) {

        for (int i = 10; i >= 1; i--) {
            System.out.println("Quedan " + i + " segundos para el despegue");
        }
        System.out.println("Despegue!");

        int numero = 7;

        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " X " + i + " = " + (numero * i));
        }

        for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }

        int ahorro = 0;
        int semana = 0;

        while (ahorro < 100) {
            int falta = 100 - ahorro; // ¿cuánto me falta para llegar a 100?

            if (falta < 15) { // ¿lo que falta es menos de 15?
                ahorro += falta; // meto solo lo que falta
            } else {
                ahorro += 15; // meto lo normal
            }

            semana++;
            System.out.println("Semana " + semana + ": llevo " + ahorro + " euros");
        }

    }

}
