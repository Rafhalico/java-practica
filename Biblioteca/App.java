package Biblioteca;

public class App {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        biblioteca.agregarLibro(new Libro("El Quijote", "Cervantes", 1605));
        biblioteca.agregarLibro(new Libro("Cien años de soledad", "García Márquez", 1967));
        biblioteca.agregarLibro(new Libro("La casa de los espíritus", "Isabel Allende", 1982));
        biblioteca.agregarLibro(new Libro("El amor en los tiempos del cólera", "García Márquez", 1985));

        biblioteca.prestarLibro("El Quijote");
        System.out.println("-- Despues de prestar --");
        biblioteca.mostrarTodos();
        biblioteca.devolverLibro("El Quijote");
        System.out.println("-- Despues de devolver --");
        biblioteca.mostrarTodos();

        

    }
}
