package Biblioteca;

public class Libro {
    private String titulo;
    private String autor;
    private int anio;
    private boolean prestado;

    public Libro(String titulo, String autor, int anio) {
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
        this.prestado = false;

    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnio() {
        return anio;
    }

    public boolean isPrestado() {
        return prestado;
    }

    public void prestar() {
        if (prestado) {
            throw new IllegalStateException("El libro ya esta prestado");
        }
        prestado = true;
    }

    public void devolver() {
        if (!prestado) {
            throw new IllegalStateException("El libro no esta prestado");
        }
        prestado = false;
    }

    @Override
    public String toString() {
        String estado;
        if (prestado) {
            estado = "Prestado";
        } else {
            estado = "Disponible";
        }
        return titulo + " - " + autor + " (" + anio + ") [" + estado + "]";
    }
}