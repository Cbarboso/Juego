package elieser.juego;

import java.util.ArrayList;

public class Libro {
    String titulo;
    String autor;
    int anioPublicacion;
    static int totalLibros = 0;
    static ArrayList<Libro> listaLibros = new ArrayList<>();

    public Libro(String titulo, String autor, int anioPublicacion, int numPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        totalLibros++;
        listaLibros.add(this);
        System.out.println("Libro físico agregado: " + titulo);
    }

    public Libro(String titulo, String autor, int anioPublicacion, String formato) {
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        totalLibros++;
        listaLibros.add(this);
        System.out.println("Libro electrónico agregado: " + titulo);
    }

    public Libro(String titulo, String autor, int anioPublicacion, double duracion) {
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        totalLibros++;
        listaLibros.add(this);
        System.out.println("Audiolibro agregado: " + titulo);
    }

    public static int contarLibros() {
        return totalLibros;
    }

    public static Libro buscarLibro(String titulo) {
        for (Libro l : listaLibros) {
            if (l.titulo.equalsIgnoreCase(titulo)) {
                return l;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Libro libro1 = new Libro("El Quijote", "Cervantes", 1605, 500);
        Libro libro2 = new Libro("1984", "Orwell", 1949, "EPUB");
        Libro libro3 = new Libro("Harry Potter", "Rowling", 1997, 120.5);

        System.out.println("Total de libros en la biblioteca: " + contarLibros());

        Libro buscado = buscarLibro("1984");
        if (buscado != null) {
            System.out.println("Libro encontrado: " + buscado.titulo);
        } else {
            System.out.println("Libro no encontrado.");
        }
    }
}
