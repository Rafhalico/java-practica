public class Textos {
    public static void main(String[] args) {
        String frase = "Me voy a hacer las practicas en NTT DATA";

        System.out.println(frase.length());
        System.out.println(frase.toUpperCase());
        System.out.println(frase.toLowerCase());
        System.out.println(frase.charAt(0));
        System.out.println(frase.charAt(frase.length() - 1));
        System.out.println(frase.contains("NTT"));
        login();
        int contador = contarVocales(frase);
        System.out.println("El texto tiene " + contador + " vocales.");

    }

    public static void login() {
        String usuarioGuardado = "rafa";
        String usuarioEscrito = "RAFA";

        if (usuarioGuardado.equalsIgnoreCase(usuarioEscrito)) {
            System.out.println("Bienvenido");
        } else {
            System.out.println("Usuario incorrecto");
        }

    }

    public static int contarVocales(String texto) {
        int contador = 0;

        for (int i = 0; i < texto.length(); i++) {
            char letra = texto.charAt(i);
            if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u' ||
                    letra == 'A' || letra == 'E' || letra == 'I' || letra == 'O' || letra == 'U') {
                contador++;
            }
        }
        return contador;
    }
}
