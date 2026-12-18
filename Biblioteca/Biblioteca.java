package Biblioteca;

import java.util.*;

public class Biblioteca {
    private List<Libro> estanteria;

    public Biblioteca() {
        estanteria = new ArrayList<>();
    }

    public void agregarLibro(Libro libro) {
        estanteria.add(libro);
    }

    public void mostrarTodos() {
        for (Libro libro : estanteria) {
            System.out.println(libro);
        }
    }

    public Libro buscarPorTitulo(String titulo) {
        for (Libro libro : estanteria) {
            if (libro.getTitulo().equalsIgnoreCase(titulo)) {
                return libro;
            }
        }
        throw new IllegalArgumentException("No existe el libro: " + titulo);
    }

    public void prestarLibro(String titulo) {
        Libro libroEncontrado = buscarPorTitulo(titulo);
        libroEncontrado.prestar();
    }

    public void devolverLibro(String titulo) {
        Libro libroEncontrado = buscarPorTitulo(titulo);
        libroEncontrado.devolver();
    }
}
